package dev.game;

import dev.game.gui.GameViewport;
import javafx.application.Platform;
import javafx.event.Event;
import javafx.event.EventTarget;
import javafx.event.EventType;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Button;
import javafx.scene.control.Labeled;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/**
 * Abre el juego real y lo maneja como lo haria una persona: teclas, clics y
 * lectura de los textos en pantalla. Lo usan todas las pruebas funcionales.
 *
 * Los eventos se envian directo a la ventana del juego, asi que las pruebas no
 * mueven el mouse del computador ni necesitan que la ventana tenga el foco.
 */
public final class JuegoDePrueba implements AutoCloseable {

    private static boolean javafxIniciado = false;

    private final Stage ventana;

    private JuegoDePrueba(Stage ventana) {
        this.ventana = ventana;
    }

    public static JuegoDePrueba abrir() {
        iniciarJavaFX();
        JuegoDePrueba juego = enJavaFX(() -> {
            Stage ventana = new Stage();
            new Main().start(ventana);
            // Al tamano del mundo virtual, 1 pixel de la escena equivale a 1 unidad.
            ventana.getScene().getRoot().resize(GameViewport.WORLD_WIDTH, GameViewport.WORLD_HEIGHT);
            return new JuegoDePrueba(ventana);
        });
        juego.esperarFoco();
        return juego;
    }

    /** Abre el juego y avanza hasta el mapa con el personaje por defecto. */
    public static JuegoDePrueba abrirEnMapa() {
        JuegoDePrueba juego = abrir();
        juego.presionar(KeyCode.ENTER);
        juego.presionar(KeyCode.ENTER);
        return juego;
    }

    // --- ACCIONES ---

    public void presionar(KeyCode tecla) {
        mantener(tecla);
        soltar(tecla);
    }

    /** Baja la tecla sin soltarla. Repetirlo imita la repeticion automatica del teclado. */
    public void mantener(KeyCode tecla) {
        enviarTecla(KeyEvent.KEY_PRESSED, tecla);
    }

    public void soltar(KeyCode tecla) {
        enviarTecla(KeyEvent.KEY_RELEASED, tecla);
    }

    public void escribir(String texto) {
        enJavaFX(() -> {
            for (String letra : texto.split("")) {
                dispararTecla(KeyEvent.KEY_TYPED, letra, KeyCode.UNDEFINED);
            }
            return null;
        });
    }

    public void borrarNombre() {
        enJavaFX(() -> {
            campoNombre().clear();
            return null;
        });
    }

    public void pulsarBoton(String texto) {
        enJavaFX(() -> {
            buscar(Button.class).stream()
                .filter(boton -> boton.getText().equals(texto))
                .findFirst()
                .orElseThrow(() -> new AssertionError("No hay un boton " + texto))
                .fire();
            return null;
        });
    }

    /** Clic en el mapa, a esa distancia (en unidades del mundo) del centro de la pantalla. */
    public void clicEnMapa(double desdeCentroX, double desdeCentroY) {
        enJavaFX(() -> {
            Canvas lienzo = buscar(Canvas.class).getFirst();
            double escala = lienzo.getWidth() / GameViewport.WORLD_WIDTH;
            var punto = lienzo.localToScene(
                lienzo.getWidth() / 2 + desdeCentroX * escala,
                lienzo.getHeight() / 2 + desdeCentroY * escala);
            Event.fireEvent(lienzo, new MouseEvent(MouseEvent.MOUSE_PRESSED,
                punto.getX(), punto.getY(), punto.getX(), punto.getY(), MouseButton.PRIMARY, 1,
                false, false, false, false, true, false, false, true, false, true, null));
            return null;
        });
    }

    // --- LECTURA DE LA PANTALLA ---

    public String nombreEscrito() {
        return enJavaFX(() -> campoNombre().getText());
    }

    /** Indica si algun texto visible contiene lo buscado. */
    public boolean muestra(String texto) {
        return enJavaFX(() -> buscar(Labeled.class).stream()
            .anyMatch(etiqueta -> etiqueta.getText().contains(texto)));
    }

    @Override
    public void close() {
        enJavaFX(() -> {
            ventana.close();
            return null;
        });
    }

    // --- APOYO ---

    /**
     * El sistema operativo da el foco a la ventana un momento despues de abrirla.
     * Se espera para que ese cambio no ocurra en medio de una prueba; si el sistema
     * no da el foco, se continua igual.
     */
    private void esperarFoco() {
        long limite = System.nanoTime() + TimeUnit.SECONDS.toNanos(3);
        while (!enJavaFX(ventana::isFocused) && System.nanoTime() < limite) {
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
        }
    }

    private void enviarTecla(EventType<KeyEvent> tipo, KeyCode tecla) {
        enJavaFX(() -> {
            dispararTecla(tipo, "", tecla);
            return null;
        });
    }

    private void dispararTecla(EventType<KeyEvent> tipo, String letra, KeyCode tecla) {
        Scene escena = ventana.getScene();
        // Los controles no procesan teclas hasta el primer dibujado; aqui se adelanta
        // porque la prueba escribe mas rapido de lo que podria una persona.
        escena.getRoot().applyCss();
        EventTarget destino = escena.getFocusOwner() != null ? escena.getFocusOwner() : escena;
        Event.fireEvent(destino,
            new KeyEvent(tipo, letra, letra, tecla, false, false, false, false));
    }

    private TextField campoNombre() {
        return buscar(TextField.class).getFirst();
    }

    private <T extends Node> List<T> buscar(Class<T> tipo) {
        // "*" devuelve todos los nodos de la pantalla actual.
        return ventana.getScene().getRoot().lookupAll("*").stream()
            .filter(tipo::isInstance)
            .map(tipo::cast)
            .toList();
    }

    private static synchronized void iniciarJavaFX() {
        if (javafxIniciado) return;

        CountDownLatch listo = new CountDownLatch(1);
        Platform.startup(listo::countDown);
        try {
            if (!listo.await(30, TimeUnit.SECONDS)) {
                throw new IllegalStateException("JavaFX no inicio. En Linux sin pantalla, usa xvfb-run.");
            }
        } catch (InterruptedException e) {
            throw new IllegalStateException(e);
        }
        // Cerrar la ventana de una prueba no debe apagar JavaFX para las siguientes.
        Platform.setImplicitExit(false);
        javafxIniciado = true;
    }

    /** JavaFX solo permite tocar la interfaz desde su propio hilo. */
    private static <T> T enJavaFX(Callable<T> accion) {
        FutureTask<T> tarea = new FutureTask<>(accion);
        Platform.runLater(tarea);
        try {
            return tarea.get(30, TimeUnit.SECONDS);
        } catch (Exception e) {
            throw new AssertionError("Fallo una accion en la interfaz", e);
        }
    }
}
