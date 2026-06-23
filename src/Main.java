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