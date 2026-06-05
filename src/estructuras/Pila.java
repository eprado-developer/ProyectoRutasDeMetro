package estructuras;

public class Pila<T> {
    private ListaDoblementeEnlazadas<T> list = new ListaDoblementeEnlazadas<>();

    public void push(T elemento) {
        list.addFirst(elemento);
    }

    public T pop() {
        if (isEmpty()) throw new RuntimeException("Pila vacía");
        return list.removeFirst();
    }

    public T peek() {
        if (isEmpty()) throw new RuntimeException("Pila vacía");
        return list.getFirst();
    }

    public boolean isEmpty() { return list.isEmpty(); }
    public int size() { return list.size(); }
}