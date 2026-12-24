package dev.game.modelo.habilidades;

import dev.game.modelo.entidades.Enemigo;
import dev.game.modelo.entidades.Jugador;
import dev.game.modelo.enums.RangoEnemigos;
import dev.game.modelo.enums.Razas;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HabilidadFisicaTest {

    /** Enemigo que anota el dano que recibe, para poder revisar el calculo. */
    private static class EnemigoEspia extends Enemigo {
        private double danoRecibido;

        EnemigoEspia(Razas raza) {
            super("Espia", raza, RangoEnemigos.COMUN);
        }

        @Override
        public void recibirDano(double danoFinal) {
            danoRecibido = danoFinal;
        }
    }

    @Test
    void elDanoEsElAtaquePorElMultiplicadorMenosLaDefensa() {
        EnemigoEspia objetivo = new EnemigoEspia(Razas.Goblin);

        CatalogoHabilidades.GOLPE_FUERTE.aplicarEfecto(new Jugador("Ogro", Razas.Ogro), objetivo);

        // Ogro ataca con 25 x 1.2 y el Goblin defiende 6.
        assertEquals(24.0, objetivo.danoRecibido, 0.001);
    }

    @Test
    void elDanoNuncaEsMenorQueUno() {
        EnemigoEspia objetivo = new EnemigoEspia(Razas.Orco);

        CatalogoHabilidades.GOLPE_COMUN.aplicarEfecto(new Jugador("Rimuru", Razas.Slime), objetivo);

        assertEquals(1.0, objetivo.danoRecibido);
    }
}
