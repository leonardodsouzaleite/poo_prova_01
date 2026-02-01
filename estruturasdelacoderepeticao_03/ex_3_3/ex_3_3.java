package ci.prova_01.estruturasdelacoderepeticao_03.ex_3_3;

import javax.swing.JOptionPane;

/**
 * Classe ex_3_3
 *
 * Programa desenvolvido como parte da Prova 1 da disciplina
 * de Programação Orientada a Objetos em Java.
 *
 * Exercício 3.3 – Soma até Número Negativo
 *
 * Objetivo:
 * Ler números em um laço contínuo e somar todos os números positivos
 * até que o usuário digite um número negativo. Ao digitar um número
 * negativo, o programa encerra a entrada e exibe o total acumulado.
 *
 * Interface:
 * Usa JOptionPane para entrada e saída de dados.
 */
public class ex_3_3 {

    /**
     * Ponto de entrada da aplicação.
     *
     * Corrigido para o padrão exigido pela JVM:
     * public static void main(String[] args)
     *
     * @param args argumentos de linha de comando (não utilizados)
     */
    public static void main(String[] args) {

        // Acumulador que guarda a soma dos números positivos informados
        double somador = 0;

        // Loop infinito que será interrompido quando o usuário digitar um número negativo
        while (true) {

            // Solicita um número ao usuário via caixa de diálogo
            // A entrada é uma String, que precisa ser convertida para double
            double n = Double.parseDouble(
                    JOptionPane.showInputDialog(
                            null,
                            "Digite um número: ",
                            "Somador",
                            JOptionPane.QUESTION_MESSAGE
                    )
            );

            // Se o número for negativo, interrompe o laço (condição de parada)
            if (n < 0) {
                break;
            } else {
                // Caso contrário, soma o número ao acumulador
                somador += n;
            }
        }

        // Exibe o resultado total acumulado após a condição de parada ser acionada
        JOptionPane.showMessageDialog(
                null,
                "Resultado: " + somador,
                "Resultado",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
