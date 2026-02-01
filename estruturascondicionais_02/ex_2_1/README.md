# Projeto CalculadoraSwitch

Este repositório contém um exemplo simples de aplicação em Java que implementa uma calculadora básica usando `JOptionPane` para interface com o usuário e um `switch` para selecionar a operação.

## 🎯 Objetivo
Demonstrar o uso de:
- Entrada e saída gráfica com `JOptionPane`.
- Estruturas condicionais (`switch` / `case`).
- Tratamento básico de erro (divisão por zero).
- Organização de código em package.

## 🛠️ Funcionamento do Código
O programa realiza as seguintes etapas:
1. Solicita ao usuário **Número 1** (double).
2. Solicita ao usuário **Número 2** (double).
3. Exibe um menu para escolher a operação:
   - `1` - Soma
   - `2` - Subtração
   - `3` - Multiplicação
   - `4` - Divisão
4. Executa a operação escolhida usando `switch`.
5. Trata caso de **divisão por zero** exibindo uma mensagem de erro e encerrando a execução.
6. Exibe o resultado em uma caixa de diálogo.

## 🚩 Casos de erro tratados
- **Divisão por zero**: o programa detecta quando o divisor é zero e mostra um `JOptionPane` com `JOptionPane.ERROR_MESSAGE`, evitando a divisão inválida.
- **Opção inválida**: se o usuário inserir um número fora das opções (1–4), o programa exibe uma mensagem de erro e encerra.

## 📂 Estrutura do projeto
- `package ci.prova_01.estruturascondicionais_02.ex_2_1;`
- Arquivo principal: `CalculadoraSwitch.java`

## ✅ Requisitos
- Java JDK (versão 8 ou superior recomendada).
- Ambiente que suporte exibição de janelas (não apenas terminal), já que o programa usa `JOptionPane`.

## 🚀 Como compilar e executar
1. Abra o terminal na raiz do projeto (onde está a pasta `src` ou o arquivo `.java`).
2. Compile o arquivo Java:
    ```bash
    javac src/ci/prova_01/estruturascondicionais_02/ex_2_1/CalculadoraSwitch.java
    ```
   Ajuste o caminho conforme sua organização de pastas.
3. Execute a classe (usando o classpath apropriado):
    ```bash
    java ci.prova_01.estruturascondicionais_02.ex_2_1.CalculadoraSwitch
    ```

> **Nota técnica**: Certifique-se de que a estrutura de pastas reflita o package (`ci/prova_01/estruturascondicionais_02/ex_2_1`) para que o `javac` e o `java` encontrem a classe corretamente.

## 💡 Sugestões de melhoria (próximos passos)
- Adicionar tratamento para entradas inválidas (ex.: texto em vez de número) usando `try/catch`.
- Exibir histórico de operações.
- Implementar repetição (loop) para permitir múltiplas operações sem reiniciar o programa.
- Criar testes automatizados (JUnit) para validar as operações.

## 📝 Observações finais
O método `main` está corretamente declarado como `public static void main(String[] args)`, que é o padrão exigido pelo mecanismo de execução do Java. O uso de `JOptionPane` torna o programa simples e adequado para demonstrações em sala de aula.