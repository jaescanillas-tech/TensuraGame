package dev.game.gui;

import javafx.scene.Parent;
import javafx.scene.input.KeyCode;

/** Contrato comun de todas las pantallas del juego. */
public interface Pantalla {

    /** Nodo principal que se coloca en la ventana. */
    Parent getRaiz();

    /** Se llama justo despues de colocar la pantalla en la ventana. */
    default void alMostrar() {
    }

    /** Se llama antes de cambiar a otra pantalla (detener animaciones, etc). */
    default void alOcultar() {
    }

    /**
     * Se llama una vez por cada tecla presionada.
     *
     * @return true si la pantalla uso la tecla
     */
    default boolean alPresionarTecla(KeyCode tecla) {
        return false;
    }
}
