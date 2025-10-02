public class Lista {

    No inicio;
    private int tamanho;

    public void inserirInicio(int elemento){
        No no = new No(elemento);
        no.proximo = inicio;
        inicio = no;
        tamanho++;
    }
    public void removerInicio(){
        if(inicio != null){
            inicio = inicio.proximo;
            tamanho--;

        }else{System.out.println("lista vazia");}
    }

    public void inserirFim(int elemento){
        if(inicio == null){
            inserirInicio(elemento);
        }else{
            No check = inicio;
            No no = new No(elemento);
                while(check.proximo != null){
                    check = check.proximo;
                }
                check.proximo = no;
                tamanho++;
        }
    }

    public void removerFim(){
        if(inicio == null){
            System.out.println("a lista está vazia");
        }else{
                No check = inicio;
                while(check.proximo != null){
                    No fCheck = check;
                    check = check.proximo;
                    if(check.proximo == null){
                        fCheck.proximo = null;
                        tamanho--;
                        return;
                    }
                }
                inicio = null;
                tamanho--;
                
        }
    }

    public void inserir(int local, int elemento){
        if(local <= 0){
            inserirInicio(elemento);
        }else if(local >= tamanho){
            inserirFim(elemento);
        }else{
            No no = new No(elemento);
            No check = inicio;
            for (int i = 0; i < local - 1; i++){
                check = check.proximo;
            }
                no.proximo = check.proximo;
                check.proximo = no;
                tamanho++;
        }
    }

    public void remover(int local){
        if(inicio == null || local < 0 || local >= tamanho){
            System.out.println("nã é possivel remover este indice");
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
                texto += no.elemento + " ";
                no = no.proximo;
            }
            System.out.println(texto);
        }else{System.out.println("lista vazia");}
    }
    
}
