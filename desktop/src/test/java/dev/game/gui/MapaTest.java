package dev.game.gui;

import dev.game.JuegoDePrueba;
import javafx.scene.input.KeyCode;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * El slime parte en la casilla (5, 5), en el centro de la pantalla, con 5 PM.
 * Cada casilla mide 96 x 48: la (6, 6) queda 48 unidades mas abajo.
 */
class MapaTest {

    private JuegoDePrueba juego;

    @BeforeEach
    void abrir() {
        juego = JuegoDePrueba.abrirEnMapa();
    }

    @AfterEach
    void cerrar() {
        juego.close();
    }

    private void assertPM(int esperados) {
        assertTrue(juego.muestra("(PM): " + esperados + " / 5"), "Se esperaban " + esperados + " PM");
    }

    @ParameterizedTest
    @EnumSource(value = KeyCode.class, names = {"W", "A", "S", "D", "UP", "LEFT", "DOWN", "RIGHT"})
    void cadaPasoGastaUnPM(KeyCode tecla) {
        juego.presionar(tecla);

        assertPM(4);
    }

    @Test
    void mantenerLaTeclaDaUnSoloPaso() {
        juego.mantener(KeyCode.D);
        juego.mantener(KeyCode.D);
        juego.mantener(KeyCode.D);

        assertPM(4);
    }

    @Test
    void espacioDevuelveTodosLosPM() {
        juego.presionar(KeyCode.D);
        juego.presionar(KeyCode.D);
        juego.presionar(KeyCode.SPACE);

        assertPM(5);
    }

    @Test
    void noSePuedeSalirDelMapa() {
        // Cinco pasos llevan de la fila 5 a la 0, el borde.
        for (int i = 0; i < 5; i++) {
            juego.presionar(KeyCode.W);
        }
        assertPM(0);

        juego.presionar(KeyCode.SPACE);
        juego.presionar(KeyCode.W);

        assertPM(5);
    }

    @ParameterizedTest
    @ValueSource(doubles = {48 - 15, 48, 48 + 15})
    void elClicEligeLaCasillaBajoElMouse(double y) {
        juego.clicEnMapa(0, y);

        // La casilla (6, 6) esta a dos pasos, se pulse en su mitad superior o inferior.
        assertPM(3);
    }

    @Test
    void elClicEnLaCasillaPropiaNoGastaPM() {
        juego.clicEnMapa(0, 0);

        assertPM(5);
    }

    @Test
    void elClicFueraDelAlcanceNoMueve() {
        // La casilla (8, 8) esta a seis pasos.
        juego.clicEnMapa(0, 48 * 3);

        assertPM(5);
    }
}
