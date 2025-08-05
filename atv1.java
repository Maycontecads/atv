import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double[] notas = new double[8];

        // Entrada das 8 notas anuais
        System.out.println("Digite as 8 notas anuais do aluno:");
        for (int i = 0; i < 8; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();
        }

        // Cálculo das médias bimestrais (cada bimestre tem 2 notas)
        double[] mediasBimestrais = new double[4];
        for (int i = 0; i < 4; i++) {
            mediasBimestrais[i] = (notas[2 * i] + notas[2 * i + 1]) / 2;
        }

        // Cálculo das médias semestrais (cada semestre tem 2 bimestres)
        double[] mediasSemestrais = new double[2];
        for (int i = 0; i < 2; i++) {
            mediasSemestrais[i] = (mediasBimestrais[2 * i] + mediasBimestrais[2 * i + 1]) / 2;
        }

        // Cálculo da média final (média de todas as notas)
        double somaNotas = 0;
        for (double nota : notas) {
            somaNotas += nota;
        }
        double mediaFinal = somaNotas / 8;

        // Exibir resultados
        System.out.println("\nMédias Bimestrais:");
        for (int i = 0; i < mediasBimestrais.length; i++) {
            System.out.printf("Bimestre %d: %.2f%n", (i + 1), mediasBimestrais[i]);
        }

        System.out.println("\nMédias Semestrais:");
        for (int i = 0; i < mediasSemestrais.length; i++) {
            System.out.printf("Semestre %d: %.2f%n", (i + 1), mediasSemestrais[i]);
        }

        System.out.printf("\nMédia Final: %.2f%n", mediaFinal);

        scanner.close();
    }
}
