package dev.game.sistema;

import dev.game.modelo.entidades.Enemigo;
import dev.game.modelo.enums.Razas;
import org.junit.jupiter.api.RepeatedTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GenerarEnemigosTest {

    @RepeatedTest(50)
    void elEnemigoTieneLaRazaPedidaYSuNombreIndicaElRango() {
        Enemigo enemigo = GenerarEnemigos.spawnearEnemigo(Razas.Goblin);

        assertEquals(Razas.Goblin, enemigo.getRaza());
        assertEquals("Goblin [" + enemigo.getRango().getEtiqueta() + "]", enemigo.getNombre());
    }
}
