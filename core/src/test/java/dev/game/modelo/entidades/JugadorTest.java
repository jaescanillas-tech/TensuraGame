package dev.game.modelo.entidades;

import dev.game.modelo.enums.Razas;
import dev.game.modelo.habilidades.CatalogoHabilidades;
import dev.game.modelo.habilidades.Habilidad;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class JugadorTest {

    private Jugador jugador;

    @BeforeEach
    void crearJugador() {
        jugador = new Jugador("Rimuru", Razas.Slime);
    }

    @Test
    void heredaLasEstadisticasBaseDeSuRaza() {
        assertAll(
            () -> assertEquals("Rimuru", jugador.getNombre()),
            () -> assertEquals(Razas.Slime, jugador.getRaza()),
            () -> assertEquals(Razas.Slime.getVidaBase(), jugador.getVidaMax()),
            () -> assertEquals(Razas.Slime.getEstaminaBase(), jugador.getEstaminaMaxima()),
            () -> assertEquals(Razas.Slime.getMagicuraBase(), jugador.getMagicuraMaxima()),
            () -> assertEquals(Razas.Slime.getAtcFisicoBase(), jugador.getAtaqueFisico()),
            () -> assertEquals(Razas.Slime.getAtcMagicoBase(), jugador.getAtaqueMagico()),
            () -> assertEquals(Razas.Slime.getDefFisicaBase(), jugador.getDefensaFisica()),
            () -> assertEquals(Razas.Slime.getDefMagicaBase(), jugador.getDefensaMagica()));
    }

    @Test
    void comienzaConLosRecursosLlenos() {
        assertAll(
            () -> assertEquals(jugador.getVidaMax(), jugador.getVidaActual()),
            () -> assertEquals(jugador.getEstaminaMaxima(), jugador.getEstaminaActual()),
            () -> assertEquals(jugador.getMagicuraMaxima(), jugador.getMagicuraActual()));
    }

    @Test
    void comienzaConLosValoresPropiosDelJugador() {
        assertAll(
            () -> assertEquals(0, jugador.getDinero()),
            () -> assertEquals(10, jugador.getDestreza()),
            () -> assertEquals(20, jugador.getCapInventario()),
            () -> assertEquals(0.0, jugador.getSuerte()),
            () -> assertFalse(jugador.isReqEvolucion()));
    }

    @Test
    void comienzaConLosTresGolpesBasicos() {
        assertEquals(
            List.of(CatalogoHabilidades.GOLPE_COMUN,
                CatalogoHabilidades.GOLPE_FUERTE,
                CatalogoHabilidades.GOLPE_RAPIDO),
            jugador.getHabilidades());
    }

    @Test
    void noAprendeDosVecesLaMismaHabilidad() {
        jugador.aprenderHabilidad(CatalogoHabilidades.GOLPE_COMUN);

        assertEquals(3, jugador.getHabilidades().size());
    }

    @Test
    void noAprendeUnaHabilidadNula() {
        jugador.aprenderHabilidad(null);

        assertEquals(3, jugador.getHabilidades().size());
    }

    @Test
    void cadaJugadorTieneSuPropiaListaDeHabilidades() {
        List<Habilidad> habilidadesDeOtro = new Jugador("Otro", Razas.Humano).getHabilidades();
        habilidadesDeOtro.clear();

        assertEquals(3, jugador.getHabilidades().size());
    }
}
