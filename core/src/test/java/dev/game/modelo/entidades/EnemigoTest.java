package dev.game.modelo.entidades;

import dev.game.modelo.enums.RangoEnemigos;
import dev.game.modelo.enums.Razas;
import dev.game.modelo.habilidades.CatalogoHabilidades;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class EnemigoTest {

    @ParameterizedTest
    @EnumSource(RangoEnemigos.class)
    void elRangoMultiplicaLasEstadisticasDeLaRaza(RangoEnemigos rango) {
        Razas raza = Razas.Orco;
        Enemigo enemigo = new Enemigo("Orco", raza, rango);

        assertAll(
            () -> assertEquals(raza.getVidaBase() * rango.getMultVida(), enemigo.getVidaMax()),
            () -> assertEquals(enemigo.getVidaMax(), enemigo.getVidaActual()),
            () -> assertEquals(raza.getAtcFisicoBase() * rango.getMultAtaque(), enemigo.getAtaqueFisico()),
            () -> assertEquals(raza.getAtcMagicoBase() * rango.getMultAtaque(), enemigo.getAtaqueMagico()),
            // La defensa es entera: los decimales se descartan.
            () -> assertEquals((int) (raza.getDefFisicaBase() * rango.getMultDefensa()), enemigo.getDefensaFisica()),
            () -> assertEquals((int) (raza.getDefMagicaBase() * rango.getMultDefensa()), enemigo.getDefensaMagica()));
    }

    @Test
    void elGoblinSueltaUnaEspada() {
        Enemigo goblin = new Enemigo("Goblin", Razas.Goblin, RangoEnemigos.COMUN);

        assertEquals(1, goblin.getTablaDrops().size());
        assertEquals("Espada", goblin.getTablaDrops().getFirst().getItem().getNombre());
    }

    @Test
    void unaRazaSinDropsDefinidosTieneLaTablaVacia() {
        assertTrue(new Enemigo("Humano", Razas.Humano, RangoEnemigos.COMUN).getTablaDrops().isEmpty());
    }

    @Test
    void comienzaSinHabilidadesYPuedeAprenderlas() {
        Enemigo enemigo = new Enemigo("Goblin", Razas.Goblin, RangoEnemigos.COMUN);
        assertTrue(enemigo.getHabilidades().isEmpty());

        enemigo.aprenderHabilidad(CatalogoHabilidades.GOLPE_COMUN);

        assertEquals(1, enemigo.getHabilidades().size());
    }
}
