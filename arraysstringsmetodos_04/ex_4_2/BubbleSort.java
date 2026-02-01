package ci.prova_01.arraysstringsmetodos_04.ex_4_2;

import javax.swing.JOptionPane;
import java.util.Arrays;

/**
 * Classe BubbleSort
 *
 * Exercício 4.2 – Ordenação de um array utilizando o algoritmo Bubble Sort.
 *
 * Código desenvolvido como parte da Prova 1 / Lista de Exercícios da disciplina
 * Programação Orientada a Objetos em Java.
 *
 * Objetivo:
 * - Criar um array de inteiros com tamanho definido pelo usuário.
 * - Preencher o array com valores aleatórios entre 0 e 100.
 * - Ordenar os valores utilizando o algoritmo Bubble Sort.
 * - Exibir o array antes e depois da ordenação.
 */
public class BubbleSort {

    /**
     * Método principal da aplicação.
     * Ponto de entrada padrão exigido pela JVM.
     *
     * @param args argumentos de linha de comando (não utilizados)
     */
    public static void main(String[] args) {

        // Solicita ao usuário o tamanho máximo do array (até 50 posições)
        int limite = Integer.parseInt(JOptionPane.showInputDialog(
                null,
                "Coloque o número limite para o array (no máximo 50).",
                "Mensagem",
                JOptionPane.QUESTION_MESSAGE
        ));

        // Declaração do array com o tamanho informado
        int[] array = new int[limite];

        // Preenchimento do array com números aleatórios entre 0 e 100
        for (int i = 0; i < limite; i++) {
            array[i] = (int) (Math.random() * 101);
        }

        // Armazena a representação do array antes da ordenação
        String mensagemAnt = "Array antes do BubbleSort: " + Arrays.toString(array);

        /*
         * Implementação do algoritmo Bubble Sort:
         * - O laço externo executa até que nenhuma troca seja necessária.
         * - A variável 'verificador' indica se o array já está ordenado.
         */
        while (true) {

            // Assume que o array já está ordenado
            boolean verificador = true;

            // Percorre o array comparando elementos vizinhos
            for (int i = 1; i < limite; i++) {

                int atual = array[i - 1];
                int vizinho = array[i];

                // Se os elementos estiverem fora de ordem, realiza a troca
                if (atual > vizinho) {
                    int aux = atual;
                    array[i - 1] = vizinho;
                    array[i] = aux;

                    // Indica que houve troca, logo o array ainda não está ordenado
                    verificador = false;
                }

            }

            // Se nenhuma troca foi feita, o array está ordenado
            if (verificador) {
                break;
            }
        }

        // Exibe o array antes da ordenação no console
        System.out.println(mensagemAnt);

        // Armazena a representação do array após a ordenação
        String mensagemDep = "Array Depois do BubbleSort: " + Arrays.toString(array);

        // Exibe o array ordenado no console
        System.out.println(mensagemDep);

        // Exibe os resultados em uma caixa de diálogo
        JOptionPane.showMessageDialog(
                null,
                mensagemAnt + "\n" + mensagemDep,
                "Resultado",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
