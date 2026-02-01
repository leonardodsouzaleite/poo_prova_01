# Projeto Ex_3_2 – Tabuada

Este repositório contém um programa em Java desenvolvido como parte da
**Prova 1 / Lista de Exercícios** da disciplina **Programação Orientada a Objetos**.

O exercício explora o uso de **laços de repetição** para geração de resultados
sequenciais a partir de um valor informado pelo usuário.

---

## 🎯 Objetivo
Solicitar ao usuário um número inteiro e exibir a **tabuada desse número**
de 1 até 10.

---

## 🛠️ Funcionamento do Código
O programa executa os seguintes passos:

1. Solicita ao usuário um número inteiro via `JOptionPane`.
2. Converte a entrada para o tipo `int`.
3. Utiliza um laço `for` que varia de `1` a `10`.
4. Em cada iteração:
    - Calcula o valor da multiplicação (`n * i`)
    - Constrói a saída utilizando `StringBuilder`
5. Exibe a tabuada completa em uma caixa de diálogo.

---

## 📂 Estrutura do Projeto
- **Package**:  
  `ci.prova_01.estruturasdelacoderepeticao_03.ex_3_2`
- **Classe principal**:  
  `ex_3_2.java`
- **Entrada/Saída**:  
  `javax.swing.JOptionPane`

---

## 📚 Conceitos abordados
- Estruturas de repetição (`for`)
- Operações aritméticas
- Uso da classe `StringBuilder`
- Conversão de tipos (`String` → `int`)
- Interface gráfica simples com `JOptionPane`

---

## 🚀 Como compilar e executar
1. Certifique-se de ter o **JDK** instalado.
2. Navegue até o diretório raiz do projeto.
3. Compile o arquivo:
   ```bash
   javac src/ci/prova_01/estruturasdelacoderepeticao_03/ex_3_2/ex_3_2.java
