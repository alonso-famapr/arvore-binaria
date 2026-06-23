# Árvore Binária em Java

## Objetivo

Este projeto implementa uma **Árvore Binária de Busca (Binary Search Tree - BST)** em Java para fins didáticos na disciplina de **Estrutura de Dados I**.

O objetivo é compreender como estruturas hierárquicas funcionam internamente, permitindo armazenar e localizar elementos de forma organizada.

---

## Versão do Java utilizada em sala de aula

- Java 21

---

## Conceitos Fundamentais

Uma Árvore Binária é uma estrutura de dados composta por nós (*nodes*).

Cada nó armazena:

- Um valor
- Uma referência para o filho da esquerda
- Uma referência para o filho da direita

Exemplo:

```text
          [50]
         /    \
      [30]    [70]
      /  \    /  \
   [20][40][60][80]
```

---

## Terminologia

### Raiz (Root)

Primeiro nó da árvore.

```text
          [50]
             ↑
           Raiz
```

---

### Nó Pai

Um nó que possui filhos.

```text
          [50]
         /    \
      [30]    [70]
```

O nó 50 é pai dos nós 30 e 70.

---

### Nó Filho

Um nó ligado a um nó pai.

```text
          [50]
         /    \
      [30]    [70]
```

Os nós 30 e 70 são filhos do nó 50.

---

### Nó Folha

Um nó que não possui filhos.

```text
          [50]
         /    \
      [30]    [70]
      /  \    /  \
   [20][40][60][80]
```

Os nós 20, 40, 60 e 80 são folhas.

---

## Regra da Árvore Binária de Busca (BST)

Para cada nó:

- Valores menores ficam à esquerda.
- Valores maiores ficam à direita.

Exemplo:

```text
          [50]
         /    \
      [30]    [70]
```

Como:

```java
30 < 50
```

o valor 30 fica à esquerda.

E:

```java
70 > 50
```

o valor 70 fica à direita.

---

## Estrutura do Projeto

```text
src/
 ├── Node.java
 ├── ArvoreBinaria.java
 └── Main.java
```

---

## Classe Node

Representa cada elemento da árvore.

```java
public class Node {

    int valor;
    Node esquerda;
    Node direita;

    public Node(int valor) {
        this.valor = valor;
        this.esquerda = null;
        this.direita = null;
    }

}
```

---

## Classe ArvoreBinaria

Responsável por armazenar e manipular a árvore.

### Atributos

```java
private Node raiz;
```

A variável raiz aponta para o primeiro elemento da árvore.

---

### Inserção

A inserção percorre a árvore até encontrar uma posição livre.

Exemplo:

```java
arvore.inserir(50);
arvore.inserir(30);
arvore.inserir(70);
```

Resultado:

```text
          [50]
         /    \
      [30]    [70]
```

---

### Busca

A busca compara o valor procurado com os nós visitados.

Exemplo:

```java
arvore.buscar(40);
```

Retorna:

```java
true
```

se o valor existir.

Caso contrário:

```java
false
```

---

### Exibição em Ordem (In-Order)

Percorre a árvore na seguinte sequência:

1. Esquerda
2. Raiz
3. Direita

Exemplo:

```text
          [50]
         /    \
      [30]    [70]
      /  \    /  \
   [20][40][60][80]
```

Saída:

```text
20 30 40 50 60 70 80
```

Observe que os valores aparecem em ordem crescente.

---

## Exemplo de Utilização

```java
public class Main {

    public static void main(String[] args) {

        ArvoreBinaria arvore = new ArvoreBinaria();

        arvore.inserir(50);
        arvore.inserir(30);
        arvore.inserir(70);
        arvore.inserir(20);
        arvore.inserir(40);
        arvore.inserir(60);
        arvore.inserir(80);

        System.out.println("Árvore em ordem:");

        arvore.exibirEmOrdem();

        System.out.println(
            "Buscar 40: " +
            arvore.buscar(40)
        );

        System.out.println(
            "Buscar 100: " +
            arvore.buscar(100)
        );
    }
}
```

---

## Resultado da Execução

```text
Árvore em ordem:
20 30 40 50 60 70 80

Buscar 40: true
Buscar 100: false
```

---

## Inserção Passo a Passo

Inserindo:

```text
50
30
70
20
40
60
80
```

### Passo 1

```text
[50]
```

---

### Passo 2

```text
    [50]
    /
 [30]
```

---

### Passo 3

```text
    [50]
    /  \
 [30] [70]
```

---

### Passo 4

```text
       [50]
      /    \
   [30]   [70]
   /
[20]
```

---

### Passo 5

```text
       [50]
      /    \
   [30]   [70]
   /  \
[20] [40]
```

---

### Passo 6

```text
       [50]
      /    \
   [30]   [70]
   /  \    /
[20] [40][60]
```

---

### Passo 7

```text
          [50]
         /    \
      [30]    [70]
      /  \    /  \
   [20][40][60][80]
```

---

## Complexidade

| Operação | Melhor Caso | Pior Caso |
|-----------|------------|------------|
| Inserção | O(log n) | O(n) |
| Busca | O(log n) | O(n) |
| Percurso | O(n) | O(n) |

---

## Vantagens

- Estrutura dinâmica.
- Não possui tamanho fixo.
- Organização hierárquica.
- Busca eficiente em árvores balanceadas.
- Base para estruturas mais avançadas.

---

## Limitações

- Pode ficar desbalanceada.
- Em casos extremos comporta-se como uma lista ligada.

Exemplo:

```text
[10]
   \
   [20]
      \
      [30]
         \
         [40]
```

Nesse cenário as operações passam a ter custo O(n).

---

## Aplicações

Árvores binárias são utilizadas em:

- Sistemas de busca.
- Indexação de bancos de dados.
- Compiladores.
- Sistemas de arquivos.
- Estruturas AVL.
- Árvores Rubro-Negras (Red-Black Tree).

---

## Conclusão

A Árvore Binária é uma das estruturas de dados mais importantes da computação. Ela permite armazenar informações de forma hierárquica e realizar operações de busca, inserção e navegação de maneira eficiente.

Esta implementação foi construída com finalidade didática para demonstrar os conceitos fundamentais de árvores binárias utilizando Java 21 sem o uso de recursividade.