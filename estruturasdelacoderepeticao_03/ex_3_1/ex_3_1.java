package ci.prova_01.estruturasdelacoderepeticao_03.ex_3_1;

import javax.swing.JOptionPane;

/**
 * Classe Ex_3_1
 *
 * Programa desenvolvido como parte da Prova 1 da disciplina
 * de Programação Orientada a Objetos em Java.
 *
 * Exercício 3.1 – Estruturas de Laço de Repetição
 *
 * Objetivo:
 * Ler 10 números inteiros digitados pelo usuário e contar
 * quantos são pares e quantos são ímpares.
 *
 * Interface:
 * Utiliza JOptionPane para entrada e saída de dados.
 */
public class ex_3_1 {

    /**
     * Método principal da aplicação.
     *
     * Corrigido para o padrão exigido pela JVM:
     * public static void main(String[] args)
     *
     * @param args argumentos de linha de comando (não utilizados)
     */
    public static void main(String[] args) {

        // Variáveis responsáveis por armazenar a quantidade
        // de números pares e ímpares
        int pares = 0, impares = 0;

        // Laço de repetição que será executado 10 vezes
        // Cada iteração solicita um número ao usuário
        for (int i = 0; i < 10; i++) {

            // Solicita um número inteiro ao usuário
            // O valor retornado é uma String e precisa ser convertido para int
            int n = Integer.parseInt(
                    JOptionPane.showInputDialog(
                            null,
                            "Digite o número: "
                    )
            );

            // Verifica se o número é par ou ímpar
            // Um número é par quando o resto da divisão por 2 é zero
            if (n % 2 == 0) {
                pares++; // Incrementa o contador de pares
            } else {
                impares++; // Incrementa o contador de ímpares
            }
        }

        // Exibe o resultado final ao usuário,
        // informando a quantidade de números pares e ímpares digitados
        JOptionPane.showMessageDialog(
                null,
                "A quantidade de Pares foi de: " + pares +
                        "\nA quantidade de Ímpares foi de: " + impares,
                "Resultado",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
