import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] notas = new double[8];
        for (int i = 0; i < 8; i++) {
            while (true) {
                System.out.print("Informe a nota " + (i + 1) + " (0 a 10): ");
                if (!sc.hasNextDouble()) {
                    System.out.println("Entrada inválida. Digite um número.");
                    sc.next(); // descarta token inválido
                    continue;
                }
                double n = sc.nextDouble();
                if (n < 0 || n > 10) {
                    System.out.println("Nota fora do intervalo. Tente novamente.");
                    continue;
                }
                notas[i] = n;
                break;
            }
        }

        // Médias bimestrais (2 notas por bimestre)
        double[] mediasBim = new double[4];
        for (int b = 0; b < 4; b++) {
            mediasBim[b] = (notas[2 * b] + notas[2 * b + 1]) / 2.0;
        }

        // Médias semestrais (2 bimestres por semestre)
        double[] mediasSem = new double[2];
        mediasSem[0] = (mediasBim[0] + mediasBim[1]) / 2.0;
        mediasSem[1] = (mediasBim[2] + mediasBim[3]) / 2.0;

        // Média final (média das médias semestrais)
        double mediaFinal = (mediasSem[0] + mediasSem[1]) / 2.0;

        System.out.println("\n--- Resultados ---");
        for (int b = 0; b < 4; b++) {
            System.out.printf("Média bimestral %d: %.2f%n", (b + 1), mediasBim[b]);
        }
        for (int s = 0; s < 2; s++) {
            System.out.printf("Média semestral %d: %.2f%n", (s + 1), mediasSem[s]);
        }
        System.out.printf("Média final: %.2f%n", mediaFinal);

        sc.close();
    }
}