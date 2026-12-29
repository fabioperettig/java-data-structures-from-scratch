![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)
![Projeto Curso EBAC](https://img.shields.io/badge/Projeto--Curso--EBAC-432874?style=for-the-badge)

# ☕ Exercícios - Complexidade Assintótica

**Anotações de estudo:**

| Index    | Classe                                                                         | Estudo       |
|----------|--------------------------------------------------------------------------------|--------------|
| Exerc. 1 | [IntStack](src/main/java/com/fabioperettig/datastructures/stack/IntStack.java) | Stack - LIFO |
| Exerc. 2 | [IntQueue](src/main/java/com/fabioperettig/datastructures/queue/IntQueue.java) | Queue - FIFO |

## 🧪 Testes Unitários (JUnit 5)

| Estrutura | Classe de Teste | Cenários Cobertos | Comando |
| :--- | :--- | :--- | :--- |
| **Pilha (`IntStack`)** | [`IntStackTest.java`](src/test/java/stack/IntStackTest.java) | Estado inicial, LIFO, `top()`, exceções em pilha vazia | `mvn test -Dtest=IntStackTest` |
| **Fila (`IntQueue`)** | [`IntQueueTest.java`](src/test/java/queue/IntQueueTest.java) | FIFO, `front()` e `rear()`, re-enfileirar após esvaziar | `mvn test -Dtest=IntQueueTest` |


### Class Node em STACK
>'Node' é um detalhe de implementação interno do pacote stack, mantê-lo como package-private (sem Public em Class)
> evita acoplamento externo e dispensa boilerplate desnecessário.

> Criar um NODE é criar uma conexão entre elementos soltos na RAM (?)