package dev.game.gui;

import dev.game.Main;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.VBox;

/**
 * Pantalla inicial de opciones.
 *
 * En esta base solo se muestra un mensaje. Aqui puedes agregar despues
 * volumen, pantalla completa, idioma, controles y calidad grafica.
 */
public class OptionsScreen implements Pantalla {

    private final Main game;
    private final GameViewport raiz;

    public OptionsScreen(Main game) {
        this.game = game;

        Label titulo = new Label("OPCIONES");
        titulo.getStyleClass().add("titulo-opciones");

        VBox pendientes = new VBox(38,
            new Label("Volumen: pendiente"),
            new Label("Pantalla completa: pendiente"),
            new Label("Controles: pendiente"));
        pendientes.setMaxWidth(VBox.USE_PREF_SIZE);

        VBox panel = new VBox(75, titulo, pendientes,
            new Label("Presiona ESC para volver"));
        panel.getStyleClass().add("panel-opciones");
        panel.setPrefSize(680, 520);
        panel.relocate(300, 100);

        raiz = new GameViewport(GameViewport.crearFondo(), panel);
        raiz.getStyleClass().add("pantalla");
    }

    @Override
    public Parent getRaiz() {
        return raiz;
    }

    @Override
    public boolean alPresionarTecla(KeyCode tecla) {
        switch (tecla) {
            // ESC vuelve al titulo para seguir probando el flujo.
            case ESCAPE -> game.setScreen(new TitleScreen(game));
            // Atajo de desarrollo: vuelve a crear esta pantalla.
            case R -> game.setScreen(new OptionsScreen(game));
            default -> {
                return false;
            }
        }
        return true;
    }
}
