package ci.prova_01.arraysstringsmetodos_04.ex_4_5;

import javax.swing.JOptionPane;

/**
 * ex_4_5
 *
 * Exercício 4.5 – Verificação de senha
 *
 * Implementação para a Prova 1 / Lista de Exercícios da disciplina
 * Programação Orientada a Objetos em Java (2025.2).
 *
 * Observações:
 * - O método verificarSenha compara a senha informada com "Java123",
 *   desconsiderando maiúsculas/minúsculas (equalsIgnoreCase).
 * - O programa trata o caso em que o usuário pressiona "Cancelar"
 *   (JOptionPane retorna null): nesse caso a execução é encerrada.
 */
public class ex_4_5 {

    /**
     * Verifica se a senha informada é igual a "Java123" (case-insensitive).
     *
     * @param senha a senha informada pelo usuário (pode ser null)
     * @return true se a senha for igual a "Java123" (ignorando case), false caso contrário
     */
    public static boolean verificarSenha(String senha) {
        // Protege contra null e compara ignorando maiúsculas/minúsculas
        return senha != null && senha.equalsIgnoreCase("Java123");
    }

    public static void main(String[] args) {

        while (true) {
            // Exibe a caixa de diálogo para leitura da senha
            String entrada = JOptionPane.showInputDialog(
                    null,
                    "Escreva a senha:",
                    "Senha",
                    JOptionPane.QUESTION_MESSAGE
            );

            // Se o usuário apertou "Cancelar" (entrada == null), encerramos a execução
            if (entrada == null) {
                JOptionPane.showMessageDialog(
                        null,
                        "Operação cancelada pelo usuário.",
                        "Cancelado",
                        JOptionPane.INFORMATION_MESSAGE
                );
                break;
            }

            // Chama o verificador de senha
            if (verificarSenha(entrada)) {
                // Senha correta — conforme enunciado, exibimos "Acesso permitido"
                JOptionPane.showMessageDialog(
                        null,
                        "Acesso permitido"
                );
                break; // encerra o loop após sucesso
            } else {
                // Senha incorreta — pede nova tentativa
                JOptionPane.showMessageDialog(
                        null,
                        "Senha incorreta. Tente novamente.",
                        "Erro - Senha incorreta",
                        JOptionPane.ERROR_MESSAGE
                );
                // loop continua pedindo senha até acerto ou cancelamento
            }
        }
    }
}
