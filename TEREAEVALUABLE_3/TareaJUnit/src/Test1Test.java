import static org.junit.Assert.*; // Importa los métodos de comparación
import org.junit.Test;            // Importa la anotación para pruebas

public class Test1Test {

    @Test
    public void testMultiplica() {
        System.out.println("Ejecutando: multiplica");
        int a = 2;
        int b = 2;
        Test1 instance = new Test1();
        int expResult = 4; // Resultado esperado
        int result = instance.multiplica(a, b);

        // Verifica si el resultado real es igual al esperado
        assertEquals(expResult, result);
    }

    @Test
    public void testFactorial() {
        System.out.println("Ejecutando: factorial");
        int numero = 3;
        Test1 instance = new Test1();
        int expResult = 6; // El factorial de 3 es 3 * 2 * 1 = 6
        int result = instance.factorial(numero);

        assertEquals(expResult, result);
    }
}