package dev.game.gui;

import javafx.scene.Node;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Region;

/**
 * Configuracion visual compartida por todas las pantallas.
 *
 * El juego se diseña como si siempre midiera 1280x720.
 * GameViewport adapta esa resolucion a ventanas mas grandes o pequenas
 * sin deformar los elementos. Si la proporcion cambia, deja franjas del
 * color de fondo en lugar de estirar la imagen.
 */
public class GameViewport extends Region {

    public static final double WORLD_WIDTH = 1280;
    public static final double WORLD_HEIGHT = 720;

    private final Pane mundo = new Pane();

    public GameViewport(Node... elementos) {
        mundo.getChildren().addAll(elementos);
        mundo.setPickOnBounds(false);
        setPickOnBounds(false);
        // La ventana puede ser mas pequena que el mundo virtual.
        setMinSize(0, 0);
        getChildren().add(mundo);
    }

    /** Cuantas veces cabe el mundo virtual en un area de ese tamano. */
    public static double calcularEscala(double ancho, double alto) {
        return Math.min(ancho / WORLD_WIDTH, alto / WORLD_HEIGHT);
    }

    /** Imagen de fondo que ocupa todo el mundo virtual. */
    public static ImageView crearFondo() {
        ImageView fondo = new ImageView(Recursos.imagen(Recursos.FONDO));
        fondo.setFitWidth(WORLD_WIDTH);
        fondo.setFitHeight(WORLD_HEIGHT);
        return fondo;
    }

    @Override
    protected void layoutChildren() {
        double escala = calcularEscala(getWidth(), getHeight());

        // JavaFX escala desde el centro del nodo, por eso basta con centrarlo.
        mundo.resizeRelocate(
            (getWidth() - WORLD_WIDTH) / 2, (getHeight() - WORLD_HEIGHT) / 2,
            WORLD_WIDTH, WORLD_HEIGHT);
        mundo.setScaleX(escala);
        mundo.setScaleY(escala);
    }
}
