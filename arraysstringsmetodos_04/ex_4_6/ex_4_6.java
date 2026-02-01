package ci.prova_01.arraysstringsmetodos_04.ex_4_6;

import java.util.Arrays;
import javax.swing.JOptionPane;

/**
 * Classe ex_4_6
 *
 * Exercício 4.6 – Classificação de palavras por tamanho
 *
 * O programa lê 10 palavras do usuário, separa as que são maiores que 7
 * caracteres das que são menores ou iguais a 7 e depois exibe os resultados.
 */
public class ex_4_6 {

    /**
     * Exibe todas as palavras consideradas "grandes" (> 7 caracteres),
     * junto com seus tamanhos.
     *
     * @param array01 array com palavras grandes
     * @param limite  quantidade de palavras válidas neste array
     */
    static void palavrasGrandes(String[] array01, int limite) {

        StringBuilder string = new StringBuilder();
        string.append("Palavras grandes (> 7):\n");

        for (int i = 0; i < limite; i++) {
            string.append((i + 1) + "° Palavra: " + array01[i]
                    + ". Tamanho: " + array01[i].length() + "\n");
        }

        System.out.println(string.toString());
    }

    /**
     * Exibe todas as palavras consideradas "pequenas" (<= 7 caracteres),
     * junto com seus tamanhos.
     *
     * @param array02 array com palavras pequenas
     * @param limite  quantidade de palavras válidas neste array
     */
    static void palavrasPequenas(String[] array02, int limite) {

        StringBuilder string = new StringBuilder();
        string.append("Palavras pequenas (<= 7):\n");

        for (int i = 0; i < limite; i++) {
            string.append((i + 1) + "° Palavra: " + array02[i]
                    + ". Tamanho: " + array02[i].length() + "\n");
        }

        System.out.println(string.toString());
    }

    /**
     * Ponto de entrada da aplicação (padrão JVM).
     *
     * @param args argumentos de linha de comando (não utilizados)
     */
    public static void main(String[] args) {

        // Arrays para armazenar as 10 palavras e as duas partes (grandes e pequenas)
        String[] array = new String[10];
        String[] array01 = new String[10]; // palavras maiores que 7
        int a = 0; // contador de palavras grandes
        String[] array02 = new String[10]; // palavras <= 7
        int b = 0; // contador de palavras pequenas

        // Loop para leitura de cada uma das 10 palavras
        for (int i = 0; i < 10; i++) {

            array[i] = JOptionPane.showInputDialog(
                    null,
                    "Escreva a palavra.",
                    "Palavra " + (i + 1),
                    JOptionPane.QUESTION_MESSAGE
            );

            // Verifica se a palavra é "grande" ou "pequena"
            if (array[i] != null) {
                if (array[i].length() > 7) {
                    array01[a] = array[i];
                    a++;
                } else {
                    array02[b] = array[i];
                    b++;
                }
            }
        }

        // Exibe as palavras grandes e pequenas
        palavrasGrandes(array01, a);
        palavrasPequenas(array02, b);

        // Mostra os arrays completos no console (para debug/visualização)
        System.out.println(Arrays.toString(array));
        System.out.println(Arrays.toString(array01));
        System.out.println(Arrays.toString(array02));
    }
}
