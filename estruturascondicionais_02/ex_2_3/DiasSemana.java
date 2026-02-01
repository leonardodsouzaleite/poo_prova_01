package ci.prova_01.estruturascondicionais_02.ex_2_3;

import javax.swing.JOptionPane;

/**
 * DiasSemana
 *
 * Programa simples que mapeia um número (1-7) para o dia da semana
 * usando a estrutura switch-case.
 *
 * Contexto: exercício 2.3 da Lista de Exercícios / Prova 1 -
 * Disciplina: Programação Orientada a Objetos (Java).
 */

public class DiasSemana {

    /**
     * Ponto de entrada da aplicação.
     * Utiliza o padrão exigido pela JVM: public static void main(String[] args)
     *
     * @param args argumentos de linha de comando (não utilizados)
     */
    public static void main(String[] args) {

        // Exibe uma caixa de diálogo pedindo um número entre 1 e 7.
        // O retorno do JOptionPane é uma String, que é convertida para int.
        int dia = Integer.parseInt(
                JOptionPane.showInputDialog(
                        null,
                        "Digite um número de 1 a 7:",
                        "Dia da Semana",
                        JOptionPane.QUESTION_MESSAGE
                )
        );

        // Variável que armazenará o nome do dia correspondente ao número informado.
        String nomeDia;

        // Mapear o número ao dia da semana com switch-case.
        // Cada case atribui o nome do dia e encerra com break.
        switch (dia) {
            case 1:
                nomeDia = "Domingo";
                break;
            case 2:
                nomeDia = "Segunda-feira";
                break;
            case 3:
                nomeDia = "Terça-feira";
                break;
            case 4:
                nomeDia = "Quarta-feira";
                break;
            case 5:
                nomeDia = "Quinta-feira";
                break;
            case 6:
                nomeDia = "Sexta-feira";
                break;
            case 7:
                nomeDia = "Sábado";
                break;
            default:
                // Caso o valor digitado não esteja entre 1 e 7, definimos mensagem de erro.
                nomeDia = "Dia inválido";
        }

        // Mostra o resultado ao usuário em uma caixa de diálogo informativa.
        JOptionPane.showMessageDialog(
                null,
                nomeDia,
                "Resultado",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
