import static org.junit.Assert.*;
import org.junit.Test;

public class ConversorTest {
    @Test
    public void testTemperaturas() {
        Conversor instance = new Conversor();

        // Farenheit a Celsius: -40 -> -40 | 32 -> 0
        assertEquals(-40.0, instance.fahrenheittocelsius(-40), 0.01);
        assertEquals(0.0, instance.fahrenheittocelsius(32), 0.01);

        // Celsius a Fahrenheit: -5 -> 23 | 15 -> 59
        assertEquals(23.0, instance.celsiustofahrenheit(-5), 0.01);
        assertEquals(59.0, instance.celsiustofahrenheit(15), 0.01);
    }
}