public class App {
    public static void main(String[] args) throws Exception {
        Lista l1 = new Lista();
        l1.exibirLista();
        l1.inserirFim(4);
        l1.exibirLista();
        l1.removerFim();
        l1.exibirLista();
        l1.inserirInicio(3);
        l1.exibirLista();
        l1.inserirInicio(2);
        l1.exibirLista();
        l1.inserirInicio(1);
        l1.exibirLista();
        l1.inserirInicio(0);
        l1.exibirLista();
        l1.inserirFim(5);
        l1.inserirFim(6);
        l1.inserirFim(7);
        l1.exibirLista();
        l1.removerFim();
        l1.exibirLista();
        l1.removerFim();
        l1.exibirLista();
        l1.inserir(1, 89);
        l1.exibirLista();
        l1.remover(1);
        l1.exibirLista();
        System.out.println(l1.getTamanho());
        l1.remover(1);
        l1.exibirLista();

    }
}
