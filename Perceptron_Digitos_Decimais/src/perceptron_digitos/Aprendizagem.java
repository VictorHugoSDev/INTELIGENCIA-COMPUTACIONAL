package perceptron_digitos;

import java.util.Scanner;

public class Aprendizagem {

    // Matriz de entrada X e Alvos T
    private static double[][] x = {
            { 1, 1, 1, 1, 1, 0, 1, 1, 0, 1, 1, 0, 1, 1, 1, 1 }, // 0
            { 1, 0, 1, 0, 0, 1, 0, 0, 1, 0, 0, 1, 0, 0, 1, 0 }, // 1
            { 1, 1, 1, 1, 0, 0, 1, 1, 1, 1, 1, 0, 0, 1, 1, 1 }, // 2
            { 1, 1, 1, 1, 0, 0, 1, 1, 1, 1, 0, 0, 1, 1, 1, 1 }, // 3
            { 1, 1, 0, 1, 1, 0, 1, 1, 1, 1, 0, 0, 1, 0, 0, 1 }, // 4
            { 1, 1, 1, 1, 1, 0, 0, 1, 1, 1, 0, 0, 1, 1, 1, 1 }, // 5
            { 1, 1, 1, 1, 1, 0, 0, 1, 1, 1, 1, 0, 1, 1, 1, 1 }, // 6
            { 1, 1, 1, 1, 0, 0, 1, 0, 0, 1, 0, 0, 1, 0, 0, 1 }, // 7
            { 1, 1, 1, 1, 1, 0, 1, 1, 1, 1, 1, 0, 1, 1, 1, 1 }, // 8
            { 1, 1, 1, 1, 1, 0, 1, 1, 1, 1, 0, 0, 1, 1, 1, 1 } // 9
    };

    private static double[][] t = {
            { 1, 1, 1, 1 }, { 1, 1, 1, -1 }, { 1, 1, -1, 1 }, { 1, 1, -1, -1 },
            { 1, -1, 1, 1 }, { 1, -1, 1, -1 }, { 1, -1, -1, 1 }, { 1, -1, -1, -1 },
            { -1, 1, 1, 1 }, { -1, 1, 1, -1 }
    };

    private static double[][] w = new double[16][4];

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o Alfa (ex: 0,1): ");
        double alfa = scanner.nextDouble();
        System.out.print("Digite o Limiar (ex: 0,2): ");
        double limiar = scanner.nextDouble();

        treinar(alfa, limiar);

        while (true) {
            System.out.println("\n--- ENTRADA DE PIXELS PASSO A PASSO ---");
            double[] entrada = new double[16];
            entrada[0] = 1; // Bias automático

            for (int i = 1; i < 16; i++) {
                System.out.print("Digite o Pixel " + i + " (0 ou 1): ");
                entrada[i] = scanner.nextDouble();
            }

            System.out.println("\nCalculando...");
            double[] saidas = calcularSaida(entrada, limiar);

            System.out.print("Código de Saída: ");
            for (double s : saidas)
                System.out.print((int) s + " ");

            System.out.println("\nResultado: " + identificarDigito(saidas));
            System.out.println("---------------------------------------");
        }
    }

    private static void treinar(double alfa, double limiar) {
        int epocas = 0;
        boolean mudou;
        for (int i = 0; i < 16; i++)
            for (int j = 0; j < 4; j++)
                w[i][j] = 0;
        do {
            mudou = false;
            for (int i = 0; i < x.length; i++) {
                for (int j = 0; j < 4; j++) {
                    double yent = 0;
                    for (int k = 0; k < 16; k++)
                        yent += x[i][k] * w[k][j];
                    double f = (yent >= limiar) ? 1 : (yent <= -limiar ? -1 : 0);
                    if (f != t[i][j]) {
                        for (int k = 0; k < 16; k++)
                            w[k][j] += alfa * (t[i][j] - f) * x[i][k];
                        mudou = true;
                    }
                }
            }
            epocas++;
        } while (mudou && epocas < 1000);
        System.out.println("Rede treinada em " + epocas + " épocas.");
    }

    private static double[] calcularSaida(double[] entrada, double limiar) {
        double[] s = new double[4];
        for (int j = 0; j < 4; j++) {
            double yent = 0;
            for (int k = 0; k < 16; k++)
                yent += entrada[k] * w[k][j];
            s[j] = (yent >= limiar) ? 1 : -1;
        }
        return s;
    }

    private static String identificarDigito(double[] s) {
        for (int i = 0; i < t.length; i++) {
            boolean match = true;
            for (int j = 0; j < 4; j++)
                if (t[i][j] != s[j])
                    match = false;
            if (match)
                return "DÍGITO " + i;
        }
        return "PADRÃO DESCONHECIDO";
    }
}