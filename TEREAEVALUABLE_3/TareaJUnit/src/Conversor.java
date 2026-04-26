public class Conversor {
    // El parámetro DEBE ser double
    public double fahrenheittocelsius(double f) {
        return (f - 32) / 1.8;
    }

    public double celsiustofahrenheit(double c) {
        return (c * 1.8) + 32;
    }
}