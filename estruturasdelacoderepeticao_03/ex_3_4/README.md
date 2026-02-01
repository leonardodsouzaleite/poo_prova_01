# Projeto Ex_3_4 – Contagem de Primos

Este repositório contém um programa em Java desenvolvido como parte da
**Prova 1 / Lista de Exercícios** da disciplina **Programação Orientada a Objetos**.

## 🎯 Objetivo
Ler um número inteiro limite informado pelo usuário e identificar quantos números primos existem no intervalo **2..limite**, listando-os e exibindo a contagem total.

## 🛠️ Funcionamento do Código
1. O programa solicita ao usuário um número limite via `JOptionPane`.
2. Para cada número `i` de `2` até `limite`:
    - Assume inicialmente que `i` é primo.
    - Testa divisores potenciais `j` de `2` até `Math.sqrt(i)`.
    - Se encontrar um divisor, marca `i` como não primo e interrompe os testes.
    - Caso contrário, registra `i` como primo.
3. Registra cada primo encontrado em um `StringBuilder` e incrementa o contador.
4. Ao final, exibe a lista de primos e o número total encontrado.

## 📂 Estrutura do Projeto
- **Package**: `ci.prova_01.estruturasdelacoderepeticao_03.ex_3_4`
- **Classe principal**: `ex_3_4.java`
- **Entrada/Saída**: `javax.swing.JOptionPane`

## 📚 Conceitos abordados
- Laços `for` aninhados
- Algoritmo de verificação de primalidade com otimização (testar até raiz quadrada)
- Uso de `StringBuilder` para construção eficiente de texto
- Conversão de tipos (`String` → `int`)
- Interface gráfica simples com `JOptionPane`

## 🚀 Como compilar e executar
1. Tenha o **JDK** instalado.
2. Compile:
   ```bash
   javac src/ci/prova_01/estruturasdelacoderepeticao_03/ex_3_4/ex_3_4.java
