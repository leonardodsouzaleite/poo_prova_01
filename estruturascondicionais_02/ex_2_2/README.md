# Projeto VerificadorNotas

Este repositório contém um programa em Java desenvolvido como parte da **Prova 1 da disciplina de Programação Orientada a Objetos**, no curso de Ciência da Computação.

O projeto tem como foco a aplicação prática de **estruturas condicionais**, utilizando entrada e saída gráfica por meio da classe `JOptionPane`.

---

## 🎯 Objetivo
O objetivo do programa é:
- Solicitar ao usuário a **nota de um aluno** (valor de 0 a 10).
- Classificar a nota em categorias acadêmicas:
  - **Reprovado**
  - **Recuperação**
  - **Aprovado**
- Identificar e tratar **notas inválidas**.

---

## 🛠️ Funcionamento do Código
O programa segue o seguinte fluxo lógico:

1. Solicita a nota do aluno via `JOptionPane`.
2. Converte a entrada de texto para o tipo `double`.
3. Utiliza estruturas condicionais (`if-else`) para classificar a nota:
   - `nota <= 4` → **Reprovado**
   - `5 <= nota <= 6` → **Recuperação**
   - `7 <= nota <= 10` → **Aprovado**
   - Valores fora do intervalo → **Nota inválida**
4. Exibe o resultado em uma caixa de diálogo.

---

## 📂 Estrutura do Projeto
- **Package**:  
  `ci.prova_01.estruturascondicionais_02.ex_2_2`
- **Classe principal**:  
  `VerificadorNotas.java`
- **Interface gráfica**:  
  `javax.swing.JOptionPane`

---

## 📚 Conteúdos abordados
- Estruturas condicionais (`if`, `else if`, `else`)
- Conversão de tipos (`String` → `double`)
- Validação de dados
- Organização de código em pacotes
- Aplicações Java com interface gráfica simples

---

## 🚀 Como compilar e executar
1. Certifique-se de ter o **JDK** instalado.
2. Navegue até o diretório raiz do projeto.
3. Compile o arquivo:
   ```bash
   javac src/ci/prova_01/estruturascondicionais_02/ex_2_2/VerificadorNotas.java