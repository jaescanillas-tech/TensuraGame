package dev.game.gui;

import javafx.scene.image.Image;

import java.net.URL;

/**
 * Carga de archivos del juego.
 *
 * Las rutas son relativas a la carpeta assets (o a desktop/src/main/resources),
 * por ejemplo "imagenes/fondo/FondoTensuraGame.jpg".
 */
public final class Recursos {

    // Para cambiar el fondo, modifica solamente el nombre del archivo.
    public static final String FONDO = "imagenes/fondo/FondoTensuraGame.jpg";
    public static final String SLIME = "imagenes/fondo/prueba/Slime.png";

    private Recursos() {
    }

    public static boolean existe(String ruta) {
        return Recursos.class.getResource("/" + ruta) != null;
    }

    public static String url(String ruta) {
        URL recurso = Recursos.class.getResource("/" + ruta);
        if (recurso == null) {
            throw new IllegalArgumentException("No se encontro el recurso: " + ruta);
        }
        return recurso.toExternalForm();
    }

    public static Image imagen(String ruta) {
        return new Image(url(ruta));
    }

    /** Carga la imagen ya ajustada a ese tamano, util para imagenes muy grandes. */
    public static Image imagen(String ruta, double ancho, double alto) {
        return new Image(url(ruta), ancho, alto, false, true);
    }
}
