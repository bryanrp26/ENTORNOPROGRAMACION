import static org.junit.Assert.*;
import org.junit.Test;

public class FactorialTest {
    @Test
    public void testFactorial() {
        System.out.println("Ejecutando: testFactorial");
        Test1 instance = new Test1();
        int numero = 3;
        int expResult = 6;
        int result = instance.factorial(numero);
        assertEquals(expResult, result);
    }
}