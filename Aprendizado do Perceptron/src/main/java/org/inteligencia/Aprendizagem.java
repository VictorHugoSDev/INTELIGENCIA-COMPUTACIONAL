package org.inteligencia;

import java.util.Locale;
import java.util.Scanner;

public class Aprendizagem {

    private static double x[][] = {
            { 1, 1, 1, 1 }, { 1, 1, 1, 0 }, { 1, 1, 0, 1 }, { 1, 1, 0, 0 },
            { 1, 0, 1, 1 }, { 1, 0, 1, 0 }, { 1, 0, 0, 1 }, { 1, 0, 0, 0 }
    };

    private static double w[] = { 0, 0, 0, 0 };

    private static double t1[] = { 1, -1, -1, -1, -1, -1, -1, -1 }; // AND

    private static int epocas;

    public double somatario(int i) {
        double soma = 0;
        for (int j = 0; j < x[i].length; j++) {
            soma += x[i][j] * w[j];
        }
        return soma;
    }

    public double saida(double yent, double limiar) {
        if (yent >= limiar) {
            return 1;
        } else if (yent < -limiar)
            return -1;
        else
            return 0; // Zona de incerteza
    }

    public void atualiza(double alfa, double f, int i) {
        for (int j = 0; j < w.length; j++) {
            w[j] = w[j] + (alfa * (t1[i] - f) * x[i][j]);
        }
    }

    public double[] algoritmo(double alfa, double limiar) {
        double yent, f;
        boolean mudou;

        do {
            mudou = false;
            for (int i = 0; i < x.length; i++) {
                yent = somatario(i); // SOMATORIO DAS ENTRADAS
                f = saida(yent, limiar); // SAIDA CALCULADA
                if (f != t1[i]) {
                    atualiza(alfa, f, i); // ATUALIZACAÇÃO DOS PESOS
                    mudou = true;
                }
            }
            epocas++;

            if (epocas > 1000) {
                System.out.println("Limite de épocas atingido (1000). Treinamento interrompido.");
                break;
            }

        } while (mudou == true);
        return w;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        double alfa = 0; // Valor padrão para alfa
        double limiar;

        System.out.print("=== Perceptron Java - Configuração de Treinamento ===");

        while (alfa <= 0 || alfa > 1) {
            System.out.print("\nDigite a taxa de aprendizado (alfa) entre 0 e 1: ");
            if (scanner.hasNextDouble()) {
                alfa = scanner.nextDouble();
                if (alfa <= 0 || alfa > 1) {
                    System.out.println("Valor inválido. A taxa de aprendizado deve ser um valor real entre 0 e 1.");
                }
            } else {
                System.out.println("Entrada inválida. Por favor, digite um número.");
                scanner.next(); // Limpa a entrada inválida
            }
        }

        System.out.print("Digite o limiar (threshold) para a função de ativação: ");
        while (!scanner.hasNextDouble()) {
            System.out.println("Entrada inválida. Por favor, digite um número.");
            scanner.next(); // Limpa a entrada inválida
        }
        limiar = scanner.nextDouble();

        Aprendizagem app = new Aprendizagem();

        app.algoritmo(alfa, limiar);

        System.out.println("\n=== Resultados do Treinamento ===");
        System.out.println("Treinamento finalizado em " + epocas + " épocas.");
        System.out.println("Pesos finais:");
        for (double p : w) {
            System.out.printf("[%.3f] ", p);
        }
        System.out.println("\n==================================");

        // --- MENU DE TESTE MANUAL ---
        System.out.println("\n=== Teste Manual do Perceptron ===");
        String continuar = "s";

        while (continuar.equalsIgnoreCase("s")) {
            System.out.println("\nDigite os valores para teste (0 ou 1):");

            System.out.print("X1: ");
            double tx1 = scanner.nextDouble();

            System.out.print("X2: ");
            double tx2 = scanner.nextDouble();

            System.out.print("X3: ");
            double tx3 = scanner.nextDouble();

            double[] entradaTeste = { 1, tx1, tx2, tx3 };

            // Cálculo da saída
            double yent = 0;
            for (int j = 0; j < entradaTeste.length; j++) {
                yent += entradaTeste[j] * w[j];
            }

            double resultado = (yent >= limiar) ? 1 : -1;

            System.out.println("--------------------------------");
            System.out.println("Soma ponderada (yent): " + yent);
            System.out.println("Resultado da Redução: " + (resultado == 1 ? "ATIVO (1)" : "INATIVO (-1)"));
            System.out.println("--------------------------------");

            System.out.print("Deseja testar outro valor? (s/n): ");
            continuar = scanner.next();
        }

        System.out.println("Programa encerrado.");

        scanner.close();
    }

}