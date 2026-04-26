public class Test1 {

    // Metodo que multiplica dos números enteros
    public int multiplica(int a, int b) {
        return a * b;
    }

    // Metodo que calcula el factorial de un número
    public int factorial(int numero) {
        int factorial = numero;
        for (int i = (numero - 1); i > 1; i--) {
            factorial = factorial * i;
        }
        return factorial;
    }
}
