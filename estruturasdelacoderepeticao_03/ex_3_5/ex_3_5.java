package ci.prova_01.estruturasdelacoderepeticao_03.ex_3_5;

import javax.swing.JOptionPane;

/**
 * Classe ex_3_5
 *
 * Programa desenvolvido como parte da Prova 1 da disciplina
 * de Programação Orientada a Objetos em Java.
 *
 * Exercício 3.5 – Contagem de Elefantes
 *
 * Objetivo:
 * Imprimir frases decrescentes começando de n até 1 no formato:
 *
 * 4 elefantes elefantes elefantes elefantes incomodam
 * 3 elefantes elefantes elefantes incomodam
 * 2 elefantes elefantes incomodam
 * 1 elefante incomoda
 *
 * Observações:
 * - Usa StringBuilder para montar o texto eficientemente.
 * - Trata corretamente o singular ("elefante", "incomoda") para n == 1.
 */
public class ex_3_5 {

    /**
     * Ponto de entrada da aplicação (padrão JVM).
     *
     * @param args argumentos de linha de comando (não utilizados)
     */
    public static void main(String[] args) {

        // Lê o número total de elefantes informado pelo usuário
        int n = Integer.parseInt(
                JOptionPane.showInputDialog(
                        null,
                        "Digite o número de elefantes: ",
                        "Elefantes",
                        JOptionPane.QUESTION_MESSAGE
                )
        );

        // StringBuilder para montar o texto da saída
        StringBuilder stringElefantes = new StringBuilder();

        // Percorre de n até 1 (decrescente)
        for (int k = n; k >= 1; k--) {

            if (k == 1) {
                // Caso singular: "1 elefante incomoda"
                stringElefantes.append(k)
                        .append(" elefante incomoda");
            } else {
                // Caso plural: "k elefantes elefantes ... incomodam"
                stringElefantes.append(k).append(" ");

                // Repete a palavra "elefantes" k vezes, separada por espaço
                for (int i = 0; i < k; i++) {
                    stringElefantes.append("elefantes");
                    if (i < k - 1) {
                        stringElefantes.append(" ");
                    } else {
                        stringElefantes.append(" ");
                    }
                }

                // Verbo no plural e nova linha para a próxima frase
                stringElefantes.append("incomodam");
                stringElefantes.append("\n");
            }
        }

        // Exibe o texto resultante em uma caixa de diálogo
        JOptionPane.showMessageDialog(
                null,
                stringElefantes.toString(),
                "Elefantes",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
