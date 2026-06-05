package estructuras;

public class ListaDoblementeEnlazadas<T> {
    private Node<T> cabeza;
    private Node<T> cola;
    private int tamano;

    private static class Node<T> {
        T data;
        Node<T> previo;
        Node<T> siguiente;
        Node(T data) { this.data = data; }
    }

    public void addFirst(T data) {
        Node<T> nuevoNodo = new Node<>(data);
        if (isEmpty()) cabeza = cola = nuevoNodo;
        else {
            nuevoNodo.siguiente = cabeza;
            cabeza.previo = nuevoNodo;
            cabeza = nuevoNodo;
        }
        tamano++;
    }

    public void addLast(T data) {
        Node<T> nuevoNodo = new Node<>(data);
        if (isEmpty()) cabeza = cola = nuevoNodo;
        else {
            cola.siguiente = nuevoNodo;
            nuevoNodo.previo = cola;
            cola = nuevoNodo;
        }
        tamano++;
    }

    public T removeFirst() {
        if (isEmpty()) throw new RuntimeException("Lista vacía");
        T data = cabeza.data;
        cabeza = cabeza.siguiente;
        if (cabeza != null) cabeza.previo = null;
        else cola = null;
        tamano--;
        return data;
    }

    public T removeLast() {
        if (isEmpty()) throw new RuntimeException("Lista vacía");
        T data = cola.data;
        cola = cola.previo;
        if (cola != null) cola.siguiente = null;
        else cabeza = null;
        tamano--;
        return data;
    }

    public T get(int index) {
        if (index < 0 || index >= tamano) throw new IndexOutOfBoundsException();
        Node<T> current = cabeza;
        for (int i = 0; i < index; i++) current = current.siguiente;
        return current.data;
    }

    public T getFirst() {
        if (isEmpty()) throw new RuntimeException("Lista vacía");
        return cabeza.data;
    }

    public boolean isEmpty() { return tamano == 0; }
    public int size() { return tamano; }

    public void clear() {
        cabeza = cola = null;
        tamano = 0;
    }

    // Para iteración (opcional)
    public Node<T> getCabeza() { return cabeza; }
}