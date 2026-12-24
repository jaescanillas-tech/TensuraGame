package dev.game.gui;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GameViewportTest {

    @ParameterizedTest
    @CsvSource({
        "1280, 720, 1",    // tamano de diseno
        "2560, 1440, 2",   // el doble
        "640, 480, 0.5",   // sobra alto: manda el ancho
        "2560, 720, 1",    // sobra ancho: manda el alto
    })
    void laEscalaMantieneLaProporcion(double ancho, double alto, double esperada) {
        assertEquals(esperada, GameViewport.calcularEscala(ancho, alto));
    }
}
