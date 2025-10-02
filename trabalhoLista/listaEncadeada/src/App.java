public class App {
    public static void main(String[] args) throws Exception {
        Lista lista = new Lista();
        lista.removerInicio();
        lista.exibirLista();
        lista.inserirFim(12);
        lista.exibirLista();
        lista.inserirFim(13);
        lista.exibirLista();
        lista.inserirFim(14);
        lista.exibirLista();
        lista.inserirFim(15);
        lista.exibirLista();
        lista.inserirInicio(11);
        lista.exibirLista();
        lista.removerFim();
        lista.exibirLista();
        lista.inserir(1, 9);
        lista.exibirLista();
        lista.inserir(2, 8);
        lista.exibirLista();
        lista.inserir(1, 10);
        lista.exibirLista();
        lista.inserir(7, 15);
        lista.exibirLista();
        lista.remover(1);
        lista.exibirLista();
        System.out.println(lista.getTamanho());
    }
}

