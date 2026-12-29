![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)
![Projeto Curso EBAC](https://img.shields.io/badge/Projeto--Curso--EBAC-432874?style=for-the-badge)

# ☕ Exercícios - Complexidade Assintótica

| Index    | Classe                                                                         | Estudo       |
|----------|--------------------------------------------------------------------------------|--------------|
| Exerc. 1 | [IntStack](src/main/java/com/fabioperettig/datastructures/stack/IntStack.java) | Stack - LIFO |
| Exerc. 2 | [IntQueue](src/main/java/com/fabioperettig/datastructures/queue/IntQueue.java) | Queue - FIFO |

## Classe de Testes (JUnit 5)

| Estrutura              | Classe de Teste                                                                             | Cenários Cobertos                                    |
|------------------------|---------------------------------------------------------------------------------------------|------------------------------------------------------|
| **Pilha (`IntStack`)** | [IntStackTest.java](src/test/java/com/fabioperettig/datastructures/stack/IntStackTest.java) | LIFO, `top()`, exceções em pilha vazia               |
| **Fila (`IntQueue`)**  | [IntQueueTest.java](src/test/java/com/fabioperettig/datastructures/queue/IntQueueTest.java) | FIFO, `front()` e `rear()`, re-enfileirar e exceções |

## Anotações de estudo

**Class Node em STACK**
>'Node' é um detalhe de implementação interno do pacote stack, mantê-lo como package-private (sem Public em Class)
> evita acoplamento externo e dispensa boilerplate desnecessário.

> Criar um NODE é criar uma conexão entre elementos soltos na RAM (?)

**Classe IntQueue**
>Em estruturas LIFO, enqueue() foca no fundo da fila, enquanto dequeue() foca no início da fila.
 
------

**Fabio Peretti Guimarães | Ebac mod 1 - Avançado | JAN 2027**