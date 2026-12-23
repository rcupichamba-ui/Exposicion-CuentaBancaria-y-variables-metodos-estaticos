package ejercicio2;

public class Conversor {

    // Sobrecarga 1: Celsius a Fahrenheit
    public static double convertir(double celsius) {
        return (celsius * 9.0 / 5.0) + 32.0;
    }

    // Sobrecarga 2: Metros a Kilómetros (o conversión según unidad)
    public static double convertir(double valor, String tipo) {
        if (tipo.equalsIgnoreCase("m_a_km")) {
            return valor / 1000.0;
        } else if (tipo.equalsIgnoreCase("c_a_f")) {
            return (valor * 9.0 / 5.0) + 32.0;
        }
        return valor;
    }

    public static void main(String[] args) {
        double fahrenheit = Conversor.convertir(25.0);
        double kilometros = Conversor.convertir(1500.0, "m_a_km");

        System.out.println("25 °C en Fahrenheit: " + fahrenheit + " °F");
        System.out.println("1500 metros en Kilómetros: " + kilometros + " km");
    }
}