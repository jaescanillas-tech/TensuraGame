package dev.game.gui;

import dev.game.Main;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.VBox;

/**
 * Pantalla de titulo.
 *
 * El estilo es de RPG tactico: fondo ilustrado, panel oscuro y botones
 * grandes. Los colores y tamanos de letra estan en estilos.css.
 */
public class TitleScreen implements Pantalla {

    // Cambia estos valores para modificar el tamano del panel.
    private static final double PANEL_ANCHO = 530;
    private static final double PANEL_ALTO = 530;

    private final Main game;
    private final GameViewport raiz;

    public TitleScreen(Main game) {
        this.game = game;

        Label titulo = new Label("TENSURA GAME");
        titulo.getStyleClass().add("titulo-juego");
        Label version = new Label("Versión Alpha 1.2");

        Button nuevaPartida = crearBoton("NUEVA PARTIDA", this::nuevaPartida);
        Button opciones = crearBoton("OPCIONES",
            () -> game.setScreen(new OptionsScreen(game)));
        Button salir = crearBoton("SALIR", Platform::exit);
        VBox.setMargin(nuevaPartida, new Insets(45, 0, 0, 0));

        Label descripcion = new Label("RPG de exploracion y combate tactico");

        VBox panel = new VBox(30, new VBox(6, titulo, version),
            nuevaPartida, opciones, salir, descripcion);
        panel.getStyleClass().add("panel-titulo");
        panel.setPrefSize(PANEL_ANCHO, PANEL_ALTO);
        panel.relocate((GameViewport.WORLD_WIDTH - PANEL_ANCHO) / 2,
            (GameViewport.WORLD_HEIGHT - PANEL_ALTO) / 2);

        raiz = new GameViewport(GameViewport.crearFondo(), panel);
        raiz.getStyleClass().add("pantalla");
    }

    private Button crearBoton(String texto, Runnable accion) {
        Button boton = new Button(texto);
        boton.getStyleClass().add("boton-titulo");
        boton.setPrefSize(400, 65);
        boton.setFocusTraversable(false);
        boton.setOnAction(evento -> accion.run());
        return boton;
    }

    private void nuevaPartida() {
        game.setScreen(new PantallaCreacionPersonaje(game));
    }

    @Override
    public Parent getRaiz() {
        return raiz;
    }

    @Override
    public boolean alPresionarTecla(KeyCode tecla) {
        switch (tecla) {
            case ENTER -> nuevaPartida();
            case ESCAPE -> Platform.exit();
            // Atajo de desarrollo: vuelve a crear esta pantalla.
            case R -> game.setScreen(new TitleScreen(game));
            default -> {
                return false;
            }
        }
        return true;
    }
}
