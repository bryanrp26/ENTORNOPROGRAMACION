public class Moneda {
    // 1 euro = 0.85 dólares
    // Para pasar de euros a dólares: euros * 0.85
    public double euroDolar(double euro) {
        return euro * 0.85;
    }

    // Para pasar de dólares a euros: dolares / 0.85
    public double dolarEuro(double dolar) {
        return dolar / 0.85;
    }
}