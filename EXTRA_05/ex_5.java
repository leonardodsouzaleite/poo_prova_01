package ci.prova_01.EXTRA_05;

import java.util.Arrays;
import javax.swing.JOptionPane;

/**
 * ex_5
 *
 * Exercício EXTRA 05 – Operações com matrizes bidimensionais
 *
 * Implementação desenvolvida para a Prova 1 / Lista de Exercícios da disciplina
 * Programação Orientada a Objetos em Java (2025.2).
 *
 * Objetivo:
 * - Trabalhar com matrizes bidimensionais (4x3).
 * - Implementar métodos para soma, subtração e multiplicação
 *   elemento a elemento entre duas matrizes.
 * - Exibir os resultados formatados utilizando Arrays.deepToString().
 */
public class ex_5 {

    /**
     * Realiza a soma elemento a elemento entre duas matrizes 4x3.
     *
     * @param A primeira matriz
     * @param B segunda matriz
     * @return String formatada contendo a matriz soma
     */
    static String soma(int[][] A, int[][] B) {

        int[][] S = new int[4][3];

        // Percorre as linhas da matriz
        for (int i = 0; i < 4; i++) {

            // Percorre as colunas da matriz
            for (int j = 0; j < 3; j++) {
                S[i][j] = A[i][j] + B[i][j];
            }
        }

        return "Soma S = " + Arrays.deepToString(S);
    }

    /**
     * Realiza a subtração elemento a elemento entre duas matrizes 4x3.
     *
     * @param A primeira matriz
     * @param B segunda matriz
     * @return String formatada contendo a matriz diferença
     */
    static String subtracao(int[][] A, int[][] B) {

        int[][] D = new int[4][3];

        for (int i = 0; i < 4; i++) {

            for (int j = 0; j < 3; j++) {
                D[i][j] = A[i][j] - B[i][j];
            }
        }

        return "Subtração D = " + Arrays.deepToString(D);
    }

    /**
     * Realiza a multiplicação elemento a elemento entre duas matrizes 4x3.
     *
     * @param A primeira matriz
     * @param B segunda matriz
     * @return String formatada contendo a matriz resultante
     */
    static String multiplicacao(int[][] A, int[][] B) {

        int[][] M = new int[4][3];

        for (int i = 0; i < 4; i++) {

            for (int j = 0; j < 3; j++) {
                M[i][j] = A[i][j] * B[i][j];
            }
        }

        return "Multiplicação M = " + Arrays.deepToString(M);
    }

    /**
     * Método principal responsável pela execução do programa.
     *
     * @param args argumentos da linha de comando (não utilizados)
     */
    public static void main(String[] args) {

        // Declaração da matriz A (4x3)
        int[][] A = new int[4][3];

        // Preenchimento da matriz A com valores aleatórios entre -100 e 100
        for (int i = 0; i < 4; i++) {

            for (int j = 0; j < 3; j++) {
                A[i][j] = (int) (Math.random() * 201) - 100;
            }
        }

        // Declaração da matriz B com valores fixos
        int[][] B = {
                {2, -3, 5},
                {-1, 4, 0},
                {7, 8, -6},
                {9, -2, 1}
        };

        // Exibição das matrizes originais no console
        System.out.println("Matriz A: " + Arrays.deepToString(A));
        System.out.println("Matriz B: " + Arrays.deepToString(B));

        // Chamada dos métodos de operação
        String resultadoSoma = soma(A, B);
        String resultadoSubtracao = subtracao(A, B);
        String resultadoMultiplicacao = multiplicacao(A, B);

        // Exibição dos resultados ao usuário
        JOptionPane.showMessageDialog(
                null,
                resultadoSoma + "\n\n" +
                resultadoSubtracao + "\n\n" +
                resultadoMultiplicacao,
                "Resultado",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
