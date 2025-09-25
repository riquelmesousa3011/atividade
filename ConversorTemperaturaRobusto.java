import java.util.Scanner;

public class ConversorTemperaturaRobusto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean continuar = true;

        System.out.println("=== Conversor de Temperatura ===");

        while (continuar) {
            System.out.print("\nDigite a temperatura em graus Celsius: ");
            if (!sc.hasNextDouble()) {
                System.out.println("Entrada inválida! Digite um número válido.");
                sc.next(); // descarta entrada inválida
                continue;
            }

            double celsius = sc.nextDouble();
            // Conversão
            double fahrenheit = (celsius * 9 / 5) + 32;
            double kelvin = celsius + 273.15;

            // Exibir resultados
            System.out.printf("Temperatura em Celsius: %.2f°C%n", celsius);
            System.out.printf("Temperatura em Fahrenheit: %.2f°F%n", fahrenheit);
            System.out.printf("Temperatura em Kelvin: %.2fK%n", kelvin);

            // Perguntar se deseja continuar
            System.out.print("\nDeseja converter outra temperatura? (S/N): ");
            String resposta = sc.next().trim().toUpperCase();
            if (resposta.equals("N")) {
                continuar = false;
                System.out.println("Programa encerrado. Até mais!");
            }
        }

        sc.close();
    }
}
