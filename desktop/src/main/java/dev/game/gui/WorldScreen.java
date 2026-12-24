package dev.game.gui;

import dev.game.Main;
import dev.game.modelo.entidades.Jugador;
import javafx.application.Platform;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.VBox;

/**
 * Primera pantalla del mundo general.
 *
 * El Jugador recibido ya fue creado. Aqui podras agregar despues mapa,
 * personaje, NPC, inventario, combate y misiones.
 */
public class WorldScreen implements Pantalla {

    private final Main game;
    private final Jugador jugador;
    private final GameViewport raiz;

    public WorldScreen(Main game, Jugador jugador) {
        this.game = game;
        this.jugador = jugador;

        Label titulo = new Label("MUNDO GENERAL");
        titulo.getStyleClass().add("titulo-mundo");

        // Panel informativo temporal: despues puede ser el HUD del juego.
        VBox panel = new VBox(8, titulo,
            new Label("Nombre: " + jugador.getNombre()),
            new Label("Raza: " + jugador.getRaza()),
            new Label("Vida: " + jugador.getVidaActual()
                + " / " + jugador.getVidaMax()),
            new Label("Habilidades: " + jugador.getHabilidades().size()));
        panel.getStyleClass().add("panel-mundo");
        panel.setPrefSize(330, 160);
        panel.relocate(25, 30);

        Label mensaje = new Label("El personaje ya fue creado y esta listo.");
        mensaje.relocate(GameViewport.WORLD_WIDTH / 2 - 120,
            GameViewport.WORLD_HEIGHT / 2);
        Label ayuda = new Label("ESC: cerrar el juego");
        ayuda.relocate(50, GameViewport.WORLD_HEIGHT - 35);

        raiz = new GameViewport(GameViewport.crearFondo(), panel, mensaje, ayuda);
        raiz.getStyleClass().add("pantalla");
    }

    @Override
    public Parent getRaiz() {
        return raiz;
    }

    @Override
    public boolean alPresionarTecla(KeyCode tecla) {
        switch (tecla) {
            case ESCAPE -> Platform.exit();
            // Atajo de desarrollo: vuelve a crear esta pantalla.
            case R -> game.setScreen(new WorldScreen(game, jugador));
            default -> {
                return false;
            }
        }
        return true;
    }
}
