import java.util.Scanner;

public class TemperaturaConverter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Solicitar ao usuário que insira a temperatura em Celsius
        System.out.print("Digite a temperatura em Celsius (°C): ");
        double celsius = scanner.nextDouble();

        // Calcular a temperatura em Fahrenheit
        double fahrenheit = (celsius * 9.0 / 5.0) + 32;

        // Calcular a temperatura em Kelvin
        double kelvin = celsius + 273.15;

        // Exibir os resultados de forma clara e informativa
        System.out.println("Temperatura Original: " + celsius + "°C");
        System.out.println("Convertida para Fahrenheit: " + fahrenheit + "°F");
        System.out.println("Convertida para Kelvin: " + kelvin + " K");

        scanner.close();
    }
}