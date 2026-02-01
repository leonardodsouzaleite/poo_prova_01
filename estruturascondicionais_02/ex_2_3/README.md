# Projeto DiasSemana

Programa em Java desenvolvido como parte da **Prova 1 / Lista de Exercícios** da disciplina
**Programação Orientada a Objetos**.

> Enunciado: Exercício 2.3 — Identificar o dia da semana a partir de um número (1 a 7). :contentReference[oaicite:1]{index=1}

## 🎯 Objetivo
Receber um número inteiro de **1 a 7** e retornar o dia da semana correspondente.
Caso o número esteja fora do intervalo, exibir **"Dia inválido"**.

## 🛠️ Funcionamento do código
1. O programa solicita ao usuário, via `JOptionPane`, um número de 1 a 7.
2. Converte a entrada para `int`.
3. Utiliza `switch-case` para mapear:
    - `1` → Domingo
    - `2` → Segunda-feira
    - `3` → Terça-feira
    - `4` → Quarta-feira
    - `5` → Quinta-feira
    - `6` → Sexta-feira
    - `7` → Sábado
4. Se o número for inválido, exibe **"Dia inválido"**.
5. Exibe o resultado em uma caixa de diálogo (`JOptionPane`).

## 📂 Estrutura
- Package: `ci.prova_01.estruturascondicionais_02.ex_2_3`
- Classe principal: `DiasSemana.java`
- Interface gráfica: `javax.swing.JOptionPane`

## ✅ Requisitos
- Java JDK (8+ recomendado)
- Ambiente com suporte a janelas (não apenas terminal), pois o programa usa `JOptionPane`.

## 🚀 Como compilar e executar
1. No diretório onde está o arquivo `.java`, compile:
   ```bash
   javac -d out src/ci/prova_01/estruturascondicionais_02/ex_2_3/DiasSemana.java
