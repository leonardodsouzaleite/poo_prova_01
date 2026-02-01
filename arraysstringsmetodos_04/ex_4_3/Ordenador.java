package ci.prova_01.arraysstringsmetodos_04.ex_4_3;

/**
 * Classe Ordenador
 *
 * Responsável por ordenar um array de inteiros utilizando
 * uma variação do algoritmo Bubble Sort.
 *
 * Esta classe foi criada para separar a lógica de ordenação
 * da interface principal do programa.
 *
 * Contexto: Exercício 4.3 da Prova 1 da disciplina
 * Programação Orientada a Objetos em Java.
 */
public class Ordenador {

    /**
     * Método responsável por ordenar o array.
     *
     * ATENÇÃO:
     * Apesar de ter o mesmo nome da classe, este método NÃO é
     * um construtor, pois possui tipo de retorno (void).
     *
     * @param array  array de inteiros a ser ordenado
     * @param limite tamanho do array
     */
    public void Ordenador(int[] array, int limite) {

        // Laço externo do Bubble Sort: repete até o array estar ordenado
        while (true) {

            // Assume que o array já está ordenado
            boolean verificador = true;

            // Percorre o array comparando elementos vizinhos
            for (int i = 1; i < limite; i++) {

                int atual = array[i - 1];
                int vizinho = array[i];

                // Se os elementos estiverem fora de ordem, troca
                if (atual > vizinho) {
                    int aux = atual;
                    array[i - 1] = vizinho;
                    array[i] = aux;

                    // Indica que houve troca
                    verificador = false;
                }
            }

            // Se nenhuma troca ocorreu, o array está ordenado
            if (verificador) {
                break;
            }
        }
    }
}
