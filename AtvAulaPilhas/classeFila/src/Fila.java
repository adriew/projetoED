public class Fila {
    int[] elementos;
    int inicio;
    int fim;
    int tamanho;

    public Fila(int tamanho){
        this.elementos = new int[tamanho];
        this.tamanho = tamanho;
        this.inicio = 0;
        this.fim = 0;
    }
    public void enqueue(int valor){
        if(this.fim < this.tamanho){
            this.elementos[fim] = valor;
            System.out.printf("Elemento adicionado: %d\n", this.elementos[fim]);
            this.fim++;
        }else{System.out.println("No momento a fila está cheia.");}
    }
    public void dequeue(){
        if(inicio != fim){
            System.out.printf("Elemento removido: %d\n", this.elementos[inicio]);
            this.inicio++;
        }else{System.out.println("a fila está vazia");}
    }
    public void peek(){
        if(inicio != fim){
            System.out.printf("Inicio da fila: %d\n", this.elementos[inicio]);
        }else{System.out.println("a fila está vazia");}
    }
    public boolean isEmpty(){
        return inicio == fim;
    }
}
