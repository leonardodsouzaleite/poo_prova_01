# Questão 4.8 – Histórico de Mensagens (FIFO)

Este repositório contém a resolução da **Questão 4.8** da lista de exercícios da disciplina de **Programação Orientada a Objetos (POO)**, utilizando a linguagem **Java**.

O objetivo do exercício é trabalhar conceitos de **arrays**, **laços de repetição**, **strings** e **lógica de filas (FIFO)**.

---

## 🎯 Objetivo do Programa

O programa simula um pequeno sistema de mensagens que:

- Permite o envio de mensagens ilimitadas pelo usuário
- Mantém um histórico com **no máximo 5 mensagens**
- Remove automaticamente a mensagem mais antiga quando o limite é atingido
- Exibe o histórico atualizado **a cada nova mensagem**
- Encerra a execução quando o usuário digitar **"sair"**

---

## 🧠 Lógica Utilizada (FIFO)

O funcionamento do algoritmo segue o conceito de **FIFO (First In, First Out)**:

1. As mensagens são armazenadas em um array de tamanho fixo (5 posições)
2. Ao inserir uma nova mensagem:
   - Todas as mensagens são deslocadas uma posição para a esquerda
   - A mensagem mais antiga é descartada
   - A nova mensagem é inserida na última posição
3. O histórico exibido contém sempre as 5 mensagens mais recentes

---

## 🛠️ Conceitos Trabalhados

- Arrays em Java
- Estruturas de repetição (`for`, `while`)
- Manipulação de `String` e `StringBuilder`
- Interface gráfica com `JOptionPane`
- Controle de fluxo e lógica de filas
- Organização de código em pacotes

---

## 📂 Estrutura do Projeto

ci/  
└── prova_01/  
&nbsp;&nbsp;&nbsp;&nbsp;└── arraysstringsmetodos_04/  
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;└── ex_4_8/  
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;└── ex_4_8.java  

---

## 🚀 Como Compilar e Executar

### Pré-requisitos
- Java Development Kit (JDK) 8 ou superior

### Compilação
```bash
javac ci/prova_01/arraysstringsmetodos_04/ex_4_8/ex_4_8.java