# Projeto Ex_3_3 – Soma até Número Negativo

Programa em Java desenvolvido como parte da **Prova 1 / Lista de Exercícios**
da disciplina **Programação Orientada a Objetos**.

> Enunciado: Exercício 3.3 — Solicitar números ao usuário em um laço.  
> O programa deve somar todos os números positivos digitados até que um número negativo seja inserido. Ao final, mostrar o total acumulado. :contentReference[oaicite:1]{index=1}

## 🎯 Objetivo
Ler números repetidamente e somar apenas os números não-negativos. A leitura termina quando o usuário informa um número negativo; então o programa exibe a soma acumulada.

## 🛠️ Funcionamento do Código
1. Inicializa um acumulador (`somador`) com valor `0`.
2. Entra em um laço infinito (`while (true)`).
3. A cada iteração:
    - Solicita um número ao usuário via `JOptionPane`.
    - Converte a entrada para `double`.
    - Se o número for negativo → interrompe o laço (`break`).
    - Caso contrário → adiciona o número ao acumulador.
4. Ao terminar o laço, exibe a soma total em uma caixa de diálogo.

## 📂 Estrutura do Projeto
- **Package**: `ci.prova_01.estruturasdelacoderepeticao_03.ex_3_3`
- **Classe principal**: `ex_3_3.java`
- **Entrada/Saída**: `javax.swing.JOptionPane`

## 📚 Conceitos abordados
- Laços de repetição (`while`)
- Condição de parada (`break`)
- Acumulador/soma
- Conversão de tipos (`String` → `double`)
- Interface gráfica simples com `JOptionPane`

## 🚀 Como compilar e executar
1. Certifique-se de ter o **JDK** instalado.
2. No diretório onde o arquivo `.java` está localizado, compile:
   ```bash
   javac src/ci/prova_01/estruturasdelacoderepeticao_03/ex_3_3/ex_3_3.java
