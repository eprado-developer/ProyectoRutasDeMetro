package estructuras;

public class Cola<T> {
    private ListaDoblementeEnlazadas<T> lista = new ListaDoblementeEnlazadas<>();

    public void EnCola(T element) {
        lista.addLast(element);
    }

    public T DesCola() {
        if (isEmpty()) throw new RuntimeException("Cola vacía");
        return lista.removeFirst();
    }

    public T peek() {
        if (isEmpty()) throw new RuntimeException("Cola vacía");
        return lista.getFirst();
    }

    public boolean isEmpty() { return lista.isEmpty(); }
    public int size() { return lista.size(); }
}