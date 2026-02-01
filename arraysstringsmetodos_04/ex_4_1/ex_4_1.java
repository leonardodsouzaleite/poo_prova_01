package ci.prova_01.arraysstringsmetodos_04.ex_4_1;

import javax.swing.JOptionPane;

/**
 * Classe ex_4_1
 *
 * Exercício 4.1 – Verifica se três segmentos formam um triângulo
 * e classifica o tipo de triângulo (equilátero, isósceles, escaleno).
 *
 * Contexto: implementação para a Prova 1 / Lista de Exercícios da disciplina
 * Programação Orientada a Objetos em Java.
 */
public class ex_4_1 {

    /**
     * Ponto de entrada da aplicação (padrão JVM).
     *
     * @param args argumentos de linha de comando (não utilizados)
     */
    public static void main(String[] args) {

        // Leitura dos três lados como inteiros, usando caixas de diálogo.
        // A entrada é uma String, por isso é necessário converter para int.
        int a = Integer.parseInt(JOptionPane.showInputDialog(null, "Lado A: "));
        int b = Integer.parseInt(JOptionPane.showInputDialog(null, "Lado B: "));
        int c = Integer.parseInt(JOptionPane.showInputDialog(null, "Lado C: "));

        // Variável que armazenará a mensagem de resultado a ser exibida.
        String mensagem;

        /*
         * Verificação da condição necessária para que três segmentos formem um triângulo:
         * - Cada lado deve ser menor que a soma dos outros dois.
         *   (a < b + c) && (b < a + c) && (c < a + b)
         *
         * Se a condição for verdadeira, classifica o triângulo:
         * - Equilátero: a == b == c
         * - Isósceles: dois lados iguais
         * - Escaleno: todos os lados diferentes
         *
         * Caso contrário, informa que não forma um triângulo.
         */
        if (a < b + c && b < a + c && c < a + b) {

            // Todas as três medidas atendem à condição: agora classificar o tipo.
            if (a == b && b == c) {
                mensagem = "Triângulo equilátero";
            } else if (a == b || a == c || b == c) {
                mensagem = "Triângulo isósceles";
            } else {
                mensagem = "Triângulo escaleno";
            }

        } else {
            // Caso a condição do triângulo não seja satisfeita
            mensagem = "Não forma um triângulo";
        }

        // Exibe o resultado final em uma caixa de diálogo informativa.
        JOptionPane.showMessageDialog(
                null,
                mensagem,
                "Resultado",
                JOptionPane.INFORMATION_MESSAGE);
    }
}
