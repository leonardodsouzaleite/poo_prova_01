# Questão 4.4 – Filtragem de Palavras por Tamanho

Este repositório contém a implementação da **Questão 4.4** da lista de exercícios da disciplina de  
**Programação Orientada a Objetos em Java (POO)**.

O exercício tem como foco o uso de **arrays**, **strings**, **estruturas de repetição** e **entrada de dados com JOptionPane**.

---

## 🎯 Objetivo do Programa

O programa tem como objetivo:

- Ler **6 palavras** informadas pelo usuário
- Armazenar essas palavras em um array
- Identificar e exibir apenas as palavras que possuem **mais de 5 letras**

---

## 🧠 Lógica Utilizada

1. Um array de tamanho fixo (6 posições) é criado para armazenar as palavras
2. Um laço `for` é utilizado para realizar a leitura das palavras
3. Cada palavra é analisada com o método `length()`
4. Caso a palavra tenha mais de 5 letras, ela é adicionada ao resultado final
5. Ao término da leitura, apenas as palavras filtradas são exibidas ao usuário

---

## 🛠️ Conceitos Trabalhados

- Arrays em Java
- Manipulação de Strings
- Estruturas de repetição (`for`)
- Uso do `StringBuilder`
- Entrada e saída de dados com `JOptionPane`
- Organização de código em pacotes

---

## 📂 Estrutura do Projeto

ci/  
└── prova_01/  
&nbsp;&nbsp;&nbsp;&nbsp;└── arraysstringsmetodos_04/  
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;└── ex_4_4/  
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;└── ex_4_4.java  

---

## 🚀 Como Compilar e Executar

### Pré-requisitos
- Java Development Kit (JDK) 8 ou superior

### Compilação
```bash
javac ci/prova_01/arraysstringsmetodos_04/ex_4_4/ex_4_4.java