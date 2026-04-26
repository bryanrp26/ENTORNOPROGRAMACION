import static org.junit.Assert.*;
import org.junit.Test;

public class MonedaTest {
    @Test
    public void testCambio() {
        Moneda instance = new Moneda();

        // Testeamos 10.5 dólares a euros
        // assertEquals(esperado, actual, delta/margen de error)
        assertEquals(12.35, instance.dolarEuro(10.5), 0.01);

        // Testeamos 20.30 euros a dólares
        assertEquals(17.25, instance.euroDolar(20.30), 0.01);
    }
}