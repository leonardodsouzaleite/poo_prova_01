package ci.prova_01.arraysstringsmetodos_04.ex_4_4;

import javax.swing.JOptionPane;

/**
 * ex_4_4
 *
 * Exercício 4.4 – Filtragem de palavras por tamanho
 *
 * Implementação desenvolvida para a Prova 1 / Lista de Exercícios da disciplina
 * Programação Orientada a Objetos em Java (2025.2).
 *
 * Objetivo:
 * - Ler 6 palavras informadas pelo usuário.
 * - Armazenar as palavras em um array.
 * - Exibir apenas as palavras que possuem mais de 5 letras.
 */
public class ex_4_4 {

    /**
     * Método principal responsável pela execução do programa.
     *
     * @param args argumentos da linha de comando (não utilizados)
     */
    public static void main(String[] args) {

        // Array responsável por armazenar as seis palavras digitadas pelo usuário
        String[] palavras = new String[6];

        // StringBuilder utilizado para armazenar as palavras com mais de 5 letras
        StringBuilder resultado = new StringBuilder();

        // Laço responsável pela leitura das palavras
        for (int i = 0; i < palavras.length; i++) {

            // Solicita ao usuário a digitação de uma palavra
            palavras[i] = JOptionPane.showInputDialog(
                    null,
                    "Digite a palavra " + (i + 1) + ":",
                    "Palavra " + (i + 1),
                    JOptionPane.QUESTION_MESSAGE
            );

            // Verifica se a palavra possui mais de 5 letras
            if (palavras[i].length() > 5) {
                resultado.append(palavras[i]).append("\n");
            }
        }

        // Exibe o resultado final contendo apenas as palavras filtradas
        JOptionPane.showMessageDialog(
                null,
                "Palavras com mais de 5 letras:\n" + resultado,
                "Resultado",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
