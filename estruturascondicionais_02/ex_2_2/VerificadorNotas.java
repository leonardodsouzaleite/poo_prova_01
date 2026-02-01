package ci.prova_01.estruturascondicionais_02.ex_2_2;

import javax.swing.JOptionPane;

/**
 * Classe VerificadorNotas
 *
 * Programa desenvolvido como parte da Prova 1 da disciplina
 * de Programação Orientada a Objetos em Java.
 *
 * Objetivo:
 * Avaliar a nota de um aluno (de 0 a 10) e classificar o resultado
 * utilizando estruturas condicionais if-else.
 */
public class VerificadorNotas {

    /**
     * Método principal da aplicação.
     *
     * Este método segue o padrão exigido pela JVM:
     * public static void main(String[] args)
     *
     * Ele é o ponto inicial da execução do programa.
     */
    public static void main(String[] args) {

        // Solicita ao usuário que informe a nota do aluno
        // O valor retornado pelo JOptionPane é uma String
        // que precisa ser convertida para double
        double nota = Double.parseDouble(
                JOptionPane.showInputDialog(
                        null,
                        "Por favor a nota do aluno: "
                )
        );

        // Estrutura condicional responsável por classificar a nota

        // Nota menor ou igual a 4 → Reprovado
        if (nota <= 4) {
            JOptionPane.showMessageDialog(
                    null,
                    "Reprovado"
            );

        // Nota entre 5 e 6 → Recuperação
        } else if (nota >= 5 && nota <= 6) {
            JOptionPane.showMessageDialog(
                    null,
                    "Recuperação"
            );

        // Nota entre 7 e 10 → Aprovado
        } else if (nota >= 7 && nota <= 10) {
            JOptionPane.showMessageDialog(
                    null,
                    "Aprovado"
            );

        // Qualquer valor fora do intervalo 0–10 → Nota inválida
        } else {
            JOptionPane.showMessageDialog(
                    null,
                    "Nota invalida",
                    "ERROR",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
