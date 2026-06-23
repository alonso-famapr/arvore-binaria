public class ArvoreBinaria {

    private Node raiz;

    public ArvoreBinaria() {
        this.raiz = null;
    }

    public boolean estaVazia() {
        return raiz == null;
    }

    public void inserir(int valor) {

        Node novo = new Node(valor);

        if (raiz == null) {
            raiz = novo;
            return;
        }

        Node atual = raiz;

        while (true) {

            if (valor < atual.valor) {

                if (atual.esquerda == null) {
                    atual.esquerda = novo;
                    return;
                }

                atual = atual.esquerda;

            } else {

                if (atual.direita == null) {
                    atual.direita = novo;
                    return;
                }

                atual = atual.direita;
            }
        }
    }

    public boolean buscar(int valor) {

        Node atual = raiz;

        while (atual != null) {

            if (atual.valor == valor) {
                return true;
            }

            if (valor < atual.valor) {
                atual = atual.esquerda;
            } else {
                atual = atual.direita;
            }
        }

        return false;
    }

    public void exibirEmOrdem() {

        if (raiz == null) {
            return;
        }

        Node[] pilha = new Node[100];
        int topo = -1;

        Node atual = raiz;

        while (atual != null || topo >= 0) {

            while (atual != null) {
                pilha[++topo] = atual;
                atual = atual.esquerda;
            }

            atual = pilha[topo--];

            System.out.print(atual.valor + " ");

            atual = atual.direita;
        }

        System.out.println();
    }

    public Node getRaiz() {
        return raiz;
    }

}