# Exercício 4.2 – Bubble Sort em Java

Este repositório contém a implementação do **Exercício 4.2** da Prova/Lista de Exercícios
da disciplina **Programação Orientada a Objetos em Java**.

O projeto tem como objetivo demonstrar a aplicação de **arrays**, **estruturas de repetição**
e do algoritmo clássico de ordenação **Bubble Sort**.

---

## 🎯 Objetivo

Desenvolver um programa que:

- Solicite ao usuário o tamanho de um array (até 50 posições);
- Preencha o array com números inteiros aleatórios entre 0 e 100;
- Ordene os valores utilizando o algoritmo **Bubble Sort**;
- Exiba o array antes e depois da ordenação.

---

## 🧠 Lógica do Algoritmo Bubble Sort

O Bubble Sort funciona comparando elementos vizinhos do array e trocando-os de posição
caso estejam fora de ordem. Esse processo é repetido até que nenhuma troca seja necessária.

No código:

1. O array é preenchido com valores aleatórios.
2. Um laço `while` garante que o algoritmo continue até o array estar totalmente ordenado.
3. Um laço `for` percorre o array comparando posições adjacentes.
4. Se nenhuma troca ocorrer em uma iteração completa, o algoritmo é encerrado.

---

## 🛠️ Conceitos Utilizados

- Arrays em Java
- Estruturas de repetição (`for`, `while`)
- Algoritmos de ordenação
- Uso de variável auxiliar para troca de valores
- `StringBuilder` e `Arrays.toString()`
- Interface gráfica com `JOptionPane`
- Organização em pacotes

---

## 📂 Estrutura do Projeto

```bash
ci/
└── prova_01/
└── arraysstringsmetodos_04/
└── ex_4_2/
└── BubbleSort.java
```

---

## 🚀 Como Executar

### Pré-requisitos
- Java Development Kit (**JDK**) 8 ou superior

### Compilação
```bash
javac ci/prova_01/arraysstringsmetodos_04/ex_4_2/BubbleSort.java
