# Exercício 4.1 – Verificador de Triângulo

Implementação do **Exercício 4.1** da Prova/Lista de Exercícios da disciplina **Programação Orientada a Objetos em Java**.

> Enunciado de referência: Lista de Exercícios – Prova 1 (2025.2). :contentReference[oaicite:1]{index=1}

## Objetivo
Receber três segmentos (lados) informados pelo usuário e:
- Verificar se esses segmentos podem formar um triângulo.
- Caso formem, classificar o triângulo como:
    - **Equilátero** — três lados iguais.
    - **Isósceles** — dois lados iguais.
    - **Escaleno** — três lados diferentes.
- Caso não formem, exibir mensagem indicando que **não forma um triângulo**.

## Lógica implementada
1. Ler `a`, `b` e `c` via `JOptionPane` (conversão de `String` para `int`).
2. Checar a condição de existência do triângulo:
    - `a < b + c && b < a + c && c < a + b`
3. Se verdadeiro, aplicar a classificação por igualdade entre lados.
4. Exibir o resultado final em caixa de diálogo.

## Conceitos abordados
- Condicional composto (`if / else if / else`)
- Operações lógicas e comparação
- Conversão de tipos (`String` → `int`)
- Interface simples com `JOptionPane`
- Organização de código em pacotes

## Estrutura do projeto

```bash
ci/
└── prova_01/
└── arraysstringsmetodos_04/
└── ex_4_1/
└── ex_4_1.java
```

## Requisitos
- Java Development Kit (JDK) 8 ou superior.
- Ambiente com suporte a janelas (interface gráfica), já que o programa usa `JOptionPane`.

## Compilação e execução
1. Compilar:
```bash
javac ci/prova_01/arraysstringsmetodos_04/ex_4_1/ex_4_1.java
