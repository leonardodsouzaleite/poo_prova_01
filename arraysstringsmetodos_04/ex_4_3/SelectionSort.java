package ci.prova_01.arraysstringsmetodos_04.ex_4_3;

import java.util.Arrays;
import javax.swing.JOptionPane;

/**
 * Classe SelectionSort
 *
 * Classe principal responsável pela interação com o usuário.
 * Cria o array, preenche com valores aleatórios e delega a
 * ordenação para a classe Ordenador.
 *
 * Contexto: Exercício 4.3 da Prova 1 da disciplina
 * Programação Orientada a Objetos em Java.
 */
public class SelectionSort {

    /**
     * Método principal da aplicação (padrão JVM).
     *
     * @param args argumentos de linha de comando (não utilizados)
     */
    public static void main(String[] args) {

        // Solicita o tamanho do array
        int limite = Integer.parseInt(JOptionPane.showInputDialog(
                null,
                "Número limite do array (50 é o limite): ",
                "Limite",
                JOptionPane.QUESTION_MESSAGE
        ));

        // Criação do array
        int[] array = new int[limite];

        // Preenchimento com números aleatórios entre 0 e 100
        for (int i = 0; i < limite; i++) {
            array[i] = (int) (Math.random() * 101);
        }

        // Estado inicial do array
        String mensagemAnt = "Array antes da ordenação: " + Arrays.toString(array);

        // Instancia a classe responsável pela ordenação
        Ordenador ordenador = new Ordenador();

        // Chama o método de ordenação
        ordenador.Ordenador(array, limite);

        // Estado final do array
        String mensagemDep = "Array depois da ordenação: " + Arrays.toString(array);

        // Exibição no console
        System.out.println(mensagemAnt);
        System.out.println(mensagemDep);

        // Exibição em caixa de diálogo
        JOptionPane.showMessageDialog(
                null,
                mensagemAnt + "\n\n" + mensagemDep,
                "Resultado",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
