/** Aplicacion de escritorio: ventana y pantallas en JavaFX. */
module dev.game.desktop {
    requires dev.game.core;
    requires javafx.controls;

    // JavaFX necesita acceder a Main para poder crear la aplicacion.
    exports dev.game to javafx.graphics;
}
