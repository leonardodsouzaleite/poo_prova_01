# Exercício 4.3 – Ordenação com Classes Separadas

Implementação do **Exercício 4.3** da Prova 1 da disciplina  
**Programação Orientada a Objetos em Java**.

Este exercício tem como foco a **separação de responsabilidades**
utilizando mais de uma classe para resolver o mesmo problema.

---

## 🎯 Objetivo

Desenvolver um programa que:

- Crie um array de inteiros com tamanho definido pelo usuário;
- Preencha o array com valores aleatórios;
- Ordene o array utilizando um algoritmo de ordenação;
- Separe a lógica de ordenação da classe principal.

---

## 🧠 Arquitetura da Solução

O exercício é dividido em **duas classes**:

### 🔹 `SelectionSort`
- Classe principal (`main`);
- Responsável pela interação com o usuário;
- Cria e exibe o array;
- Chama o método de ordenação.

### 🔹 `Ordenador`
- Classe auxiliar;
- Contém o algoritmo de ordenação (Bubble Sort);
- Atua diretamente sobre o array recebido por parâmetro.

Essa separação melhora:
- Organização do código
- Reutilização
- Legibilidade
- Manutenção

---

## 🛠️ Conceitos Utilizados

- Arrays em Java
- Estruturas de repetição (`for`, `while`)
- Algoritmos de ordenação
- Passagem de arrays por referência
- Classes e métodos
- Organização em pacotes
- Interface gráfica com `JOptionPane`

---

## 📂 Estrutura do Projeto

```text
ci/
 └── prova_01/
     └── arraysstringsmetodos_04/
         └── ex_4_3/
             ├── Ordenador.java
             └── SelectionSort.java
```
## 🚀 Como Executar
### Pré-requisitos

- Java Development Kit (JDK) 8 ou superior

### Compilação
```bash
javac ci/prova_01/arraysstringsmetodos_04/ex_4_3/*.java
```

Execução
```bash
java ci.prova_01.arraysstringsmetodos_04.ex_4_3.SelectionSort
```