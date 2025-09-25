import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] notas = new double[8];
        double mediaFinal, mediaSemestre1, mediaSemestre2;
        double[] mediasBimestrais = new double[4];

        // Receber as notas do aluno
        System.out.println("Digite as 8 notas anuais do aluno:");
        for (int i = 0; i < 8; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
        }

        // Calcular médias bimestrais (2 notas por bimestre)
        for (int i = 0; i < 4; i++) {
            mediasBimestrais[i] = (notas[i * 2] + notas[i * 2 + 1]) / 2;
        }

        // Calcular médias semestrais
        mediaSemestre1 = (mediasBimestrais[0] + mediasBimestrais[1]) / 2;
        mediaSemestre2 = (mediasBimestrais[2] + mediasBimestrais[3]) / 2;

        // Calcular média final
        mediaFinal = (mediaSemestre1 + mediaSemestre2) / 2;

        // Mostrar resultados
        System.out.println("\n--- Resultados ---");
        for (int i = 0; i < 4; i++) {
            System.out.printf("%dº Bimestre: %.1f%n", i + 1, mediasBimestrais[i]);
        }
        System.out.printf("1º Semestre: %.1f%n", mediaSemestre1);
        System.out.printf("2º Semestre: %.1f%n", mediaSemestre2);
        System.out.printf("Média Final: %.1f%n", mediaFinal);

        sc.close();
    }
}
