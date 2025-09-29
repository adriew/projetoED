public class App {
    public static void main(String[] args) throws Exception {
        Fila f1 = new Fila(5);
        f1.enqueue(1);
        f1.enqueue(2);
        f1.enqueue(3);
        System.out.println(f1.isEmpty());
        f1.peek();
        f1.dequeue();
        f1.dequeue();
        f1.dequeue();
        System.out.println(f1.isEmpty());
    }
}
