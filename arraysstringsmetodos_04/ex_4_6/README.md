# Exercício 4.6 – Classificação de Palavras por Tamanho

Este repositório contém a implementação do **Exercício 4.6** da Prova/Lista de Exercícios
da disciplina **Programação Orientada a Objetos em Java**.

O objetivo é ler 10 palavras do usuário e separá-las em duas categorias:
- **Palavras grandes** (> 7 caracteres)
- **Palavras pequenas** (<= 7 caracteres)

---

## 📌 Como funciona o programa

1. O programa solicita ao usuário **10 palavras**, usando `JOptionPane`.
2. Cada palavra é analisada:
    - Se o tamanho da palavra for maior que 7 caracteres, ela vai para o grupo **grande**.
    - Caso contrário, vai para o grupo **pequeno**.
3. O programa exibe:
    - As palavras grandes com seus tamanhos.
    - As palavras pequenas com seus tamanhos.
    - Os três arrays completos no console (para visualização).

---

## 🛠️ Conceitos Utilizados

- Arrays (`String[]`)
- Laço de repetição (`for`)
- Métodos auxiliares
- Interface gráfica simples com `JOptionPane`
- Tratamento de entradas `null`
- Manipulação de `String` e método `length()`

---

## 📂 Estrutura do Projeto

```text
ci/
└── prova_01/
└── arraysstringsmetodos_04/
└── ex_4_6/
└── ex_4_6.java
```
---

## 🚀 Como compilar e executar

### Pré-requisitos
- Java Development Kit (**JDK**) 8 ou superior

### Compilação
```bash
javac ci/prova_01/arraysstringsmetodos_04/ex_4_6/ex_4_6.java
