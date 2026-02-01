package ci.prova_01.estruturascondicionais_02.ex_2_1;

import javax.swing.JOptionPane;

/**
 * CalculadoraSwitch
 *
 * Programa simples de calculadora que utiliza um menu (via JOptionPane)
 * e um comando switch para selecionar a operação aritmética.
 *
 * Observações:
 * - Trata divisão por zero exibindo uma mensagem de erro e interrompendo a execução.
 * - Mantém a interface gráfica minimalista usando apenas JOptionPane para entrada/saída.
 *
 * Este comentário de classe é adequado para incluir no README ou na documentação do repositório.
 */
public class CalculadoraSwitch {

    /**
     * Ponto de entrada da aplicação.
     *
     * @param args argumentos de linha de comando (não utilizados)
     */
    public static void main(String[] args) {

        // ----- Leitura dos operandos (entrada do usuário) -----
        // Mostrar uma caixa de diálogo pedindo "Número 1:" e converter a String recebida para double.
        double n1 = Double.parseDouble(
                JOptionPane.showInputDialog("Número 1:")
        );

        // Mostrar uma caixa de diálogo pedindo "Número 2:" e converter a String recebida para double.
        double n2 = Double.parseDouble(
                JOptionPane.showInputDialog("Número 2:")
        );

        // ----- Leitura da escolha da operação -----
        // Exibe um menu de opções (1: soma, 2: subtração, 3: multiplicação, 4: divisão)
        // e converte a resposta para int.
        int escolha = Integer.parseInt(
                JOptionPane.showInputDialog(
                        null,
                        "Escolha a operação:\n" +
                                "1 - Soma\n" +
                                "2 - Subtração\n" +
                                "3 - Multiplicação\n" +
                                "4 - Divisão",
                        "Calculadora",
                        JOptionPane.QUESTION_MESSAGE
                )
        );

        // ----- Inicialização das variáveis de resultado -----
        // result guarda o valor numérico do resultado da operação.
        // es guarda uma string com o nome da operação (usada na mensagem final).
        double result = 0;
        String es = "";

        // ----- Seleção da operação via switch -----
        // Cada case realiza a operação correspondente e atribui valores a 'result' e 'es'.
        switch (escolha) {
            case 1:
                // Soma: result recebe n1 + n2
                result = n1 + n2;
                es = "soma";
                break;

            case 2:
                // Subtração: result recebe n1 - n2
                result = n1 - n2;
                es = "subtração";
                break;

            case 3:
                // Multiplicação: result recebe n1 * n2
                result = n1 * n2;
                es = "multiplicação";
                break;

            case 4:
                // Divisão: antes de dividir, verificar divisão por zero.
                if (n2 == 0) {
                    // Se n2 for zero, exibe uma mensagem de erro e encerra o método main.
                    JOptionPane.showMessageDialog(
                            null,
                            "Erro: divisão por zero!",
                            "Erro",
                            JOptionPane.ERROR_MESSAGE
                    );
                    return; // interrompe a execução para evitar ArithmeticException ou resultado inválido
                }
                // Se não for divisão por zero, realiza a divisão normalmente.
                result = n1 / n2;
                es = "divisão";
                break;

            default:
                // Caso o usuário digite uma opção fora do intervalo esperado, exibe erro e encerra.
                JOptionPane.showMessageDialog(
                        null,
                        "Opção inválida!",
                        "Erro",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
        }

        // ----- Exibição do resultado -----
        // Após a operação ser calculada, exibe uma caixa de diálogo com o resultado final.
        JOptionPane.showMessageDialog(
                null,
                "Resultado da " + es + ": " + result
        );

    }
}