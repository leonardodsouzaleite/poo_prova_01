package ci.prova_01.estruturasdelacoderepeticao_03.ex_3_4;

import javax.swing.JOptionPane;

/**
 * Classe ex_3_4
 *
 * Programa desenvolvido como parte da Prova 1 da disciplina
 * de Programação Orientada a Objetos em Java.
 *
 * Exercício 3.4 – Contagem de Primos
 *
 * Objetivo:
 * Ler um número limite informado pelo usuário e verificar quantos números
 * entre 2 e esse limite são primos. Exibe a lista de primos encontrados
 * e a contagem total.
 *
 * Observação:
 * A verificação de primalidade usa a otimização de testar divisores apenas
 * até a raiz quadrada do número (`Math.sqrt(i)`), o que reduz as iterações.
 */
public class ex_3_4 {

    /**
     * Ponto de entrada da aplicação.
     *
     * Padrão exigido pela JVM:
     * public static void main(String[] args)
     *
     * @param args argumentos de linha de comando (não utilizados)
     */
    public static void main(String[] args) {

        // Lê o limite superior (inteiro) informado pelo usuário
        int limite = Integer.parseInt(
                JOptionPane.showInputDialog(
                        null,
                        "Número limite: ",
                        "Limite",
                        JOptionPane.QUESTION_MESSAGE
                )
        );

        // StringBuilder para montar a lista de números primos de forma eficiente
        StringBuilder primos = new StringBuilder();

        // Contador de primos encontrados
        int nPrimos = 0;

        // Índice ordinal para exibir "1° primo = 2", "2° primo = 3", ...
        int k = 0;

        // Percorre todos os números de 2 até o limite informado
        for (int i = 2; i <= limite; i++) {

            // Supomos inicialmente que 'i' é primo
            boolean primo = true;

            // Testamos potenciais divisores apenas até a raiz quadrada de 'i'.
            // Se algum divisor dividir 'i' sem resto, 'i' não é primo.
            for (int j = 2; j <= Math.sqrt(i); j++) {
                if (i % j == 0) {
                    primo = false;
                    break; // Não precisa testar mais divisores
                }
            }

            // Se permaneceu primo, incrementamos contadores e registramos na lista
            if (primo) {
                nPrimos++;
                k++;
                primos.append(k)
                        .append("° primo = ")
                        .append(i)
                        .append("\n");
            }
        }

        // Exibe a lista de primos e o total encontrado ao usuário
        JOptionPane.showMessageDialog(
                null,
                primos.toString() + "\nNúmero de primos: " + nPrimos,
                "Primos",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
