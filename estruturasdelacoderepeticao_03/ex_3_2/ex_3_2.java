package ci.prova_01.estruturasdelacoderepeticao_03.ex_3_2;

import javax.swing.JOptionPane;

/**
 * Classe ex_3_2
 *
 * Programa desenvolvido como parte da Prova 1 da disciplina
 * de Programação Orientada a Objetos em Java.
 *
 * Exercício 3.2 – Estruturas de Laço de Repetição
 *
 * Objetivo:
 * Gerar e exibir a tabuada de um número inteiro informado pelo usuário,
 * utilizando um laço de repetição.
 *
 * Interface:
 * Utiliza JOptionPane para entrada e saída de dados em interface gráfica.
 */
public class ex_3_2 {

    /**
     * Método principal da aplicação.
     *
     * Ponto inicial da execução do programa, conforme padrão exigido pela JVM:
     * public static void main(String[] args)
     *
     * @param args argumentos de linha de comando (não utilizados)
     */
    public static void main(String[] args) {

        // Solicita ao usuário um número inteiro
        // O valor retornado pelo JOptionPane é uma String
        // que é convertida para o tipo int
        int n = Integer.parseInt(
                JOptionPane.showInputDialog("Digite um número:")
        );

        // StringBuilder utilizado para montar a tabuada em formato de texto
        // de forma eficiente, evitando múltiplas concatenações de String
        StringBuilder tabuada = new StringBuilder();

        // Laço de repetição que percorre os valores de 1 até 10
        // para gerar a tabuada do número informado
        for (int i = 1; i <= 10; i++) {

            // Monta cada linha da tabuada no formato:
            // n x i = resultado
            tabuada.append(n)
                    .append(" x ")
                    .append(i)
                    .append(" = ")
                    .append(n * i)
                    .append("\n");
        }

        // Exibe a tabuada completa em uma caixa de diálogo
        JOptionPane.showMessageDialog(
                null,
                tabuada.toString(),
                "Tabuada",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
