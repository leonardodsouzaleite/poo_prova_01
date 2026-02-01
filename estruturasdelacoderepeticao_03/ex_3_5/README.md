# Projeto Ex_3_5 – Contagem de Elefantes

Programa em Java desenvolvido como parte da **Prova 1 / Lista de Exercícios**
da disciplina **Programação Orientada a Objetos**.

## 🎯 Objetivo
Imprimir frases decrescentes a partir de um número `n` informado pelo usuário,
no formato:

```bash
4 elefantes elefantes elefantes elefantes incomodam

3 elefantes elefantes elefantes incomodam

2 elefantes elefantes incomodam

1 elefante incomoda
```

O programa deve repetir a palavra "elefantes" a mesma quantidade do número atual
e ajustar o singular no final quando `n == 1`.

## 🛠️ Lógica implementada
1. Solicita ao usuário o número `n` de elefantes via `JOptionPane`.
2. Usa um laço decrescente (`for (k = n; k >= 1; k--)`) para gerar cada linha.
3. Para cada `k`:
    - Se `k == 1`: escreve `1 elefante incomoda` (singular).
    - Caso contrário: escreve `k ` seguido da palavra `elefantes` repetida `k` vezes e o verbo `incomodam`.
4. Monta toda a saída com `StringBuilder` e mostra ao final em uma caixa de diálogo.

## 📂 Estrutura
- **Package**: `ci.prova_01.estruturasdelacoderepeticao_03.ex_3_5`
- **Classe principal**: `ex_3_5.java`
- **Entrada/Saída**: `javax.swing.JOptionPane`

## 🚀 Como compilar e executar
1. Certifique-se de ter o **JDK** instalado.
2. Compile:
   ```bash
   javac src/ci/prova_01/estruturasdelacoderepeticao_03/ex_3_5/ex_3_5.java