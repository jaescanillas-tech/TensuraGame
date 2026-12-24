package dev.game.gui;

import dev.game.JuegoDePrueba;
import javafx.scene.input.KeyCode;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CreacionPersonajeTest {

    private JuegoDePrueba juego;

    @BeforeEach
    void abrir() {
        juego = JuegoDePrueba.abrir();
        juego.pulsarBoton("NUEVA PARTIDA");
    }

    @AfterEach
    void cerrar() {
        juego.close();
    }

    @Test
    void sePuedeEscribirSinHacerClicEnElCampo() {
        juego.escribir(" T");

        assertEquals("Rimuru T", juego.nombreEscrito());
    }

    @Test
    void elNombreSoloAceptaLetrasNumerosYEspacios() {
        juego.borrarNombre();
        juego.escribir("Ñu_ 9!-");

        assertEquals("Ñu 9", juego.nombreEscrito());
    }

    @Test
    void elNombreTieneComoMaximoCatorceCaracteres() {
        juego.borrarNombre();
        juego.escribir("abcdefghijklmnopq");

        assertEquals("abcdefghijklmn", juego.nombreEscrito());
    }

    @Test
    void elNombreElegidoLlegaAlMapa() {
        juego.borrarNombre();
        juego.escribir("Gobta");
        juego.presionar(KeyCode.ENTER);

        assertTrue(juego.muestra("Explorador: Gobta (Slime)"));
    }

    @Test
    void sinNombreSeUsaRimuru() {
        juego.borrarNombre();
        juego.escribir("   ");
        juego.presionar(KeyCode.ENTER);

        assertTrue(juego.muestra("Explorador: Rimuru (Slime)"));
    }
}
