package ci.devops;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class CalculatriceTest {

    private final Calculatrice calculatrice = new Calculatrice();

    @Test
    void additionneDeuxNombres() {
        assertEquals(5, calculatrice.additionner(2, 3));
    }

    @Test
    void additionneDesNombresNegatifs() {
        assertEquals(-5, calculatrice.additionner(-2, -3));
    }

    @Test
    void soustraitDeuxNombres() {
        assertEquals(4, calculatrice.soustraire(7, 3));
    }

    @Test
    void multiplieDeuxNombres() {
        assertEquals(12, calculatrice.multiplier(3, 4));
    }

    @Test
    void diviseDeuxNombres() {
        assertEquals(2, calculatrice.diviser(10, 5));
    }

    @Test
    void refuseLaDivisionParZero() {
        assertThrows(IllegalArgumentException.class, () -> calculatrice.diviser(1, 0));
    }
}
