package dev.game.modelo.enums;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RazasTest {

    @ParameterizedTest
    @EnumSource(Razas.class)
    void todaRazaTieneEstadisticasBaseValidas(Razas raza) {
        assertAll(
            () -> assertTrue(raza.getVidaBase() > 0, "vida"),
            () -> assertTrue(raza.getEstaminaBase() > 0, "estamina"),
            () -> assertTrue(raza.getMagicuraBase() >= 0, "magicura"),
            () -> assertTrue(raza.getAtcFisicoBase() >= 0, "ataque fisico"),
            () -> assertTrue(raza.getAtcMagicoBase() >= 0, "ataque magico"),
            () -> assertTrue(raza.getDefFisicaBase() >= 0, "defensa fisica"),
            () -> assertTrue(raza.getDefMagicaBase() >= 0, "defensa magica"));
    }
}
