public class Lista {
    No inicio;
    private int tamanho;

    public void inserirInicio(int valor){
        No no = new No(valor);
        no.anterior = null;
        no.proximo = inicio;
        if(inicio != null){inicio.anterior = no;}
        inicio = no;
        tamanho++;
    }

    public void removerInicio(){
        if(inicio == null){
            System.out.println("A lista está vazia.");
        }else if(inicio.proximo == null){
            inicio.anterior = null;
            inicio = null;
            tamanho--;
        }else{    
            inicio = inicio.proximo;
            inicio.anterior = null;
            tamanho--;
        }
    }
    public void inserirFim(int valor){
        if(inicio == null){
            inserirInicio(valor);
        }else{
            No no = new No(valor);
            No check = inicio;
            while(check.proximo != null){
                check = check.proximo;
            }
            check.proximo = no;
            no.anterior = check;
            tamanho++;
        }
    }

    public void removerFim(){
            if(inicio == null){
                System.out.println("A lista está vazia");
            }else{
                No check = inicio;
                while(check.proximo != null){
                    check = check.proximo;
                    if(check.proximo == null){
                        check.anterior.proximo = null;
                        check.anterior = null;
                        tamanho--;
                        return;
                    }
                }
                inicio = null;
                tamanho--;
            }
        }

    public void inserir(int local, int valor){
        if(local <= 0){
            inserirInicio(valor);
        }else if(local >= tamanho){
            inserirFim(valor);
        }else{
            No no = new No(valor);
            No check = inicio;
            for (int i = 0; i < local - 1; i++){
                check = check.proximo;
            }
            no.proximo = check.proximo;
            no.anterior = check;
            check.proximo = no;
            tamanho++;
        }
    }

    public void remover(int local){
        if(inicio == null || local < 0 || local >= tamanho){
            System.out.println("não é possivel remover");
            return;
        }else if(local == 0){
            removerInicio();
            return;
        }else if(local == tamanho - 1){
            removerFim();
            return;
        }
        No check = inicio;
        for (int i = 0; i < local - 1; i++){
            check = check.proximo;
        }
        check.proximo.anterior = check.anterior;
        check.proximo = check.proximo.proximo;
        tamanho--;
        
    }

    public int getTamanho(){
        return this.tamanho;
    }

    public void exibirLista(){
        String texto = "";
        No no = inicio;
        if(no != null){
            while(no != null){
                texto += no.valor + " ";
                no = no.proximo;
            }
            System.out.println(texto);
        }else{System.out.println("lista vazia");}
    }
}
