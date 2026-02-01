# EXTRA 05 – Operações com Matrizes Bidimensionais

Este repositório contém a implementação do **Exercício EXTRA 05** da **Prova 1 / Lista de Exercícios**
da disciplina **Programação Orientada a Objetos em Java (2025.2)**.

O exercício tem como foco o trabalho com **matrizes bidimensionais** e a criação de **métodos reutilizáveis**
para operações matemáticas.

---

## 🎯 Objetivo do Programa

O programa tem como objetivo:

- Criar duas matrizes bidimensionais de tamanho **4x3**
- Preencher uma das matrizes com valores aleatórios
- Utilizar uma segunda matriz com valores fixos
- Implementar métodos para:
  - soma de matrizes
  - subtração de matrizes
  - multiplicação elemento a elemento
- Exibir os resultados de forma organizada

---

## 🧠 Lógica Utilizada

1. A matriz **A** é preenchida com valores aleatórios entre -100 e 100
2. A matriz **B** é definida diretamente no código
3. Métodos estáticos realizam as operações matemáticas entre as matrizes
4. Cada método percorre as matrizes utilizando dois laços `for`
5. Os resultados são formatados com `Arrays.deepToString()`
6. A saída final é exibida ao usuário por meio de `JOptionPane`

---

## 🛠️ Conceitos Trabalhados

- Matrizes bidimensionais em Java
- Laços de repetição aninhados
- Criação e uso de métodos estáticos
- Passagem de matrizes como parâmetros
- Retorno de resultados formatados
- Uso da classe `Arrays`
- Entrada e saída de dados com `JOptionPane`
- Organização de código em pacotes

---

## 📂 Estrutura do Projeto

```text
   ci/
    └── prova_01/
    └── EXTRA_05/
    └── ex_5.java
```

---

## 🚀 Como Compilar e Executar

### Pré-requisitos
- Java Development Kit (JDK) 8 ou superior

### Compilação
```bash
javac ci/prova_01/EXTRA_05/ex_5.java
```

### Execução
```bash
java ci.prova_01.EXTRA_05.ex_5