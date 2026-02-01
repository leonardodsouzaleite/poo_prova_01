# Exercício 4.5 – Verificador de Senha

Implementação do **Exercício 4.5** da Prova/Lista de Exercícios da disciplina **Programação Orientada a Objetos em Java**.

O objetivo é criar um método que verifique se uma senha informada pelo usuário é igual a `"Java123"`, desconsiderando diferenças entre maiúsculas e minúsculas.

---

## 🎯 Requisitos funcionais

- Ler uma senha informada pelo usuário via `JOptionPane`.
- Verificar a senha usando comparação **case-insensitive**.
- Exibir:
    - **"Acesso permitido"** se a senha estiver correta.
    - **"Senha incorreta"** (com `JOptionPane.ERROR_MESSAGE`) se estiver errada.
- Se o usuário cancelar a entrada (pressionar **Cancelar**), encerrar a execução exibindo mensagem de cancelamento.

---

## 🛠️ Implementação

- **Classe:** `ex_4_5`
- **Método principal:** `public static void main(String[] args)`
- **Método de verificação:** `public static boolean verificarSenha(String senha)`
    - Implementado como `return senha != null && senha.equalsIgnoreCase("Java123");`

---

## 📂 Estrutura do projeto

```text
ci/
 └── prova_01/
     └── arraysstringsmetodos_04/
         └── ex_4_5/
             └── ex_4_5.java
```

---

## 🚀 Como compilar e executar

### Pré-requisito
- Java Development Kit (JDK) 8 ou superior

### Compilação
```bash
javac ci/prova_01/arraysstringsmetodos_04/ex_4_5/ex_4_5.java
```

### Execução
```bash
java ci.prova_01.arraysstringsmetodos_04.ex_4_5.ex_4_5
```