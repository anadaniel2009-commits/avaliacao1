import java.util.Scanner;

public class avaliacao1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Receber a temperatura em Celsius
        System.out.print("Digite a temperatura em Celsius (°C): ");
        double celsius = sc.nextDouble();

        // Calcular Fahrenheit
        double fahrenheit = (celsius * 9.0 / 5.0) + 32.0;

        // Calcular Kelvin
        double kelvin = celsius + 273.15;

        // Exibir os resultados
        System.out.println("\nPráticas\n");
        System.out.println("Temperatura em Celsius: " + String.format("%.2f", celsius) + " °C");
        System.out.println("Temperatura em Fahrenheit: " + String.format("%.2f", fahrenheit) + " °F");
        System.out.println("Temperatura em Kelvin: " + String.format("%.2f", kelvin) + " K");

        sc.close();
    }
}
