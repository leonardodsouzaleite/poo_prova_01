package ci.prova_01.arraysstringsmetodos_04.ex_4_8;

import javax.swing.JOptionPane;

/**
 * ex_4_8
 *
 * Exercício 4.8 – Histórico de mensagens (FIFO)
 *
 * Implementação desenvolvida para a Prova 1 / Lista de Exercícios da disciplina
 * Programação Orientada a Objetos em Java (2025.2).
 *
 * Objetivo:
 * - Permitir ao usuário enviar mensagens ilimitadas.
 * - Manter um histórico com no máximo 5 mensagens.
 * - Utilizar o conceito de FIFO (First In, First Out), removendo a mensagem
 *   mais antiga quando o limite for atingido.
 * - Exibir o histórico atualizado a cada nova mensagem enviada.
 * - Encerrar a execução quando o usuário digitar "sair" ou cancelar a entrada.
 */
public class ex_4_8 {

    /**
     * Método principal responsável pela execução do programa.
     *
     * @param args argumentos da linha de comando (não utilizados)
     */
    public static void main(String[] args) {

        // Array que armazena as cinco mensagens mais recentes
        String[] historico = new String[5];

        // Contador global para numeração sequencial das mensagens
        int totalMensagens = 0;

        // Laço principal que permite o envio contínuo de mensagens
        while (true) {

            // Solicita ao usuário a digitação de uma nova mensagem
            String entrada = JOptionPane.showInputDialog(
                    null,
                    "Digite uma mensagem (ou 'sair' para encerrar):",
                    "Chat",
                    JOptionPane.QUESTION_MESSAGE
            );

            // Encerra a execução caso o usuário cancele ou digite "sair"
            if (entrada == null || entrada.equalsIgnoreCase("sair")) {
                break;
            }

            /*
             * Implementação da lógica FIFO (First In, First Out):
             * As mensagens são deslocadas uma posição para a esquerda,
             * descartando automaticamente a mais antiga.
             */
            for (int i = 0; i < historico.length - 1; i++) {
                historico[i] = historico[i + 1];
            }

            // Insere a nova mensagem na última posição do array
            historico[historico.length - 1] = entrada;

            // Incrementa o contador total de mensagens
            totalMensagens++;

            // Constrói a string de saída com o histórico atualizado
            StringBuilder resultado = new StringBuilder();
            resultado.append("Histórico (5 mensagens mais recentes):\n\n");

            // Calcula a numeração correta das mensagens exibidas
            int numeroMensagem = totalMensagens - historico.length + 1;
            if (numeroMensagem < 1) {
                numeroMensagem = 1;
            }

            // Percorre o array exibindo apenas as posições preenchidas
            for (int i = 0; i < historico.length; i++) {
                if (historico[i] != null) {
                    resultado.append("Mensagem ")
                             .append(numeroMensagem)
                             .append(": ")
                             .append(historico[i])
                             .append("\n");
                    numeroMensagem++;
                }
            }

            // Exibe o histórico atualizado ao usuário
            JOptionPane.showMessageDialog(
                    null,
                    resultado.toString(),
                    "Histórico",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }
}
