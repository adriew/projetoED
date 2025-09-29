public class Pilha{

    int[] elementos;
    int topo = 0;
    int tamanho; //////apenas por conveniencia 
    public Pilha(int tamanho){
        this.elementos = new int[tamanho];
        this.tamanho = tamanho;
    }

    public void push(int valor){
        if(topo < tamanho){
            this.elementos[topo] = valor;
            topo++;
        }else{System.out.println("não há mais espaços em sua pilha");}
    }
    public void pop(){
        if(topo > 0 && this.elementos[topo - 1] != 0){
            this.elementos[topo - 1] = 0;
            topo--;
        }else{System.out.println("Sua pilha está vazia");}
    }
    public void peek(){
        if(topo > 0){
            System.out.printf("O topo da pilhe é: %d\n", this.elementos[topo - 1]);
        }else{System.err.println("Pilha vazia.");}
    }
    public boolean isEmpty(){
        return topo == 0;
    }
    
}