# Projeto Ex_3_1 – Pares e Ímpares

Este repositório contém um programa em Java desenvolvido como parte da
**Prova 1 / Lista de Exercícios** da disciplina **Programação Orientada a Objetos**.

O exercício tem como foco a aplicação de **estruturas de repetição**
e **estruturas condicionais**.

---

## 🎯 Objetivo
Ler **10 números inteiros** digitados pelo usuário e:
- Contar quantos números são **pares**
- Contar quantos números são **ímpares**
- Exibir o total de cada categoria ao final da execução

---

## 🛠️ Funcionamento do Código
O programa executa os seguintes passos:

1. Inicializa dois contadores:
    - `pares`
    - `impares`
2. Utiliza um laço `for` para repetir a leitura de números **10 vezes**.
3. A cada iteração:
    - Solicita um número inteiro ao usuário via `JOptionPane`
    - Converte a entrada para `int`
    - Verifica se o número é par ou ímpar usando o operador `%`
4. Incrementa o contador correspondente.
5. Ao final do laço, exibe o resultado em uma caixa de diálogo.

---

## 📂 Estrutura do Projeto
- **Package**:  
  `ci.prova_01.estruturasdelacoderepeticao_03.ex_3_1`
- **Classe principal**:  
  `ex_3_1.java`
- **Entrada/Saída**:  
  `javax.swing.JOptionPane`

---

## 📚 Conceitos abordados
- Estruturas de repetição (`for`)
- Estruturas condicionais (`if-else`)
- Operador módulo (`%`)
- Contadores
- Conversão de tipos (`String` → `int`)
- Interface gráfica simples com `JOptionPane`

---

## 🚀 Como compilar e executar
1. Certifique-se de ter o **JDK** instalado.
2. Navegue até o diretório raiz do projeto.
3. Compile o arquivo:
   ```bash
   javac src/ci/prova_01/estruturasdelacoderepeticao_03/ex_3_1/ex_3_1.java
