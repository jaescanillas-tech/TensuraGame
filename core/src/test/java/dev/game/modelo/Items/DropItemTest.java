package dev.game.modelo.Items;

import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DropItemTest {

    private final Item pocion = new Item("Pocion", 5, "Recupera vida");

    @RepeatedTest(50)
    void conProbabilidadTotalLaCantidadQuedaEntreElMinimoYElMaximo() {
        // El constructor recibe primero el maximo y despues el minimo.
        int cantidad = new DropItem(pocion, 1.0, 5, 2).calculardrop();

        assertTrue(cantidad >= 2 && cantidad <= 5, "cantidad: " + cantidad);
    }

    @Test
    void conProbabilidadNegativaNuncaSueltaNada() {
        // Con 0 exacto existe una posibilidad infima de soltar, porque compara con <=.
        assertEquals(0, new DropItem(pocion, -1, 5, 2).calculardrop());
    }

    @Test
    void conMinimoIgualAlMaximoLaCantidadEsFija() {
        assertEquals(3, new DropItem(pocion, 1.0, 3, 3).calculardrop());
    }
}
