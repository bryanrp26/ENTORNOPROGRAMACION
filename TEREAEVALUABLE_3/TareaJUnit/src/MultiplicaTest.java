import static org.junit.Assert.*;
import org.junit.Test;

public class MultiplicaTest {
    @Test
    public void testMultiplica() {
        System.out.println("Ejecutando: testMultiplica");
        Test1 instance = new Test1();
        int a = 2;
        int b = 2;
        int expResult = 4;
        int result = instance.multiplica(a, b);
        assertEquals(expResult, result);
    }
}