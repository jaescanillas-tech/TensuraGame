package dev.game.gui;

import dev.game.JuegoDePrueba;
import javafx.scene.input.KeyCode;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class NavegacionTest {

    private JuegoDePrueba juego;

    @BeforeEach
    void abrir() {
        juego = JuegoDePrueba.abrir();
    }

    @AfterEach
    void cerrar() {
        juego.close();
    }

    @Test
    void elJuegoComienzaEnElTitulo() {
        assertTrue(juego.muestra("TENSURA GAME"));
    }

    @Test
    void deOpcionesSeVuelveAlTituloConEscape() {
        juego.pulsarBoton("OPCIONES");
        assertTrue(juego.muestra("Volumen"));

        juego.presionar(KeyCode.ESCAPE);
        assertTrue(juego.muestra("TENSURA GAME"));
    }

    @Test
    void conLosBotonesSeLlegaDelTituloAlMapa() {
        juego.pulsarBoton("NUEVA PARTIDA");
        assertTrue(juego.muestra("RITUAL DE REENCARNACION"));

        juego.pulsarBoton("INICIAR AVENTURA [ENTER]");
        assertTrue(juego.muestra("Explorador: Rimuru (Slime)"));
    }

    @Test
    void conEnterSeLlegaDelTituloAlMapa() {
        juego.presionar(KeyCode.ENTER);
        assertTrue(juego.muestra("RITUAL DE REENCARNACION"));

        juego.presionar(KeyCode.ENTER);
        assertTrue(juego.muestra("Explorador: Rimuru (Slime)"));
    }

    @Test
    void mantenerEnterNoSaltaLaCreacionDePersonaje() {
        juego.mantener(KeyCode.ENTER);
        juego.mantener(KeyCode.ENTER);

        assertTrue(juego.muestra("RITUAL DE REENCARNACION"));
    }
}
