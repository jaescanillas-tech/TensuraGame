package dev.game;

import dev.game.gui.Pantalla;
import dev.game.gui.Recursos;
import dev.game.gui.TitleScreen;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.util.EnumSet;
import java.util.Set;

public class Main extends Application {

    private static final double ANCHO_VENTANA = 640;
    private static final double ALTO_VENTANA = 480;

    private final Set<KeyCode> teclasPresionadas = EnumSet.noneOf(KeyCode.class);
    private Scene escena;
    private Pantalla pantallaActual;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage ventana) {
        escena = new Scene(new Pane(), ANCHO_VENTANA, ALTO_VENTANA);
        escena.getStylesheets().add(Recursos.url("estilos.css"));
        escena.addEventFilter(KeyEvent.KEY_PRESSED, this::teclaPresionada);
        escena.addEventFilter(KeyEvent.KEY_RELEASED,
            evento -> teclasPresionadas.remove(evento.getCode()));

        // Si la ventana pierde el foco no llega el KEY_RELEASED de las teclas
        // que seguian presionadas, asi que se olvidan todas.
        ventana.focusedProperty().addListener((observable, antes, tieneFoco) -> {
            if (!tieneFoco) {
                teclasPresionadas.clear();
            }
        });

        // Esta es la primera pantalla que se muestra al abrir el juego.
        // Para cambiar la pantalla inicial, reemplaza TitleScreen por otra clase.
        setScreen(new TitleScreen(this));

        ventana.setTitle("TensuraGame");
        ventana.getIcons().add(Recursos.imagen("logo.png"));
        ventana.setScene(escena);
        ventana.show();
    }

    /** Reemplaza la pantalla visible por otra. */
    public void setScreen(Pantalla nueva) {
        if (pantallaActual != null) {
            pantallaActual.alOcultar();
        }
        pantallaActual = nueva;
        escena.setRoot(nueva.getRaiz());
        nueva.alMostrar();
    }

    /**
     * Avisa a la pantalla actual una sola vez por pulsacion: JavaFX repite
     * KEY_PRESSED mientras la tecla sigue abajo y esas repeticiones se ignoran.
     */
    private void teclaPresionada(KeyEvent evento) {
        boolean primeraVez = teclasPresionadas.add(evento.getCode());
        if (primeraVez && pantallaActual.alPresionarTecla(evento.getCode())) {
            evento.consume();
        }
    }
}
