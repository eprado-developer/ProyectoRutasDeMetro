package estructuras;

import modelo.Estacion;

public class Grafo<T> {
    // Usamos HashTable de T -> DoubleLinkedList<Edge<T>>
    private TablaHash<T, ListaDoblementeEnlazadas<Arista<T>>> adj;
    private ListaDoblementeEnlazadas<T> vertices;

    public Grafo() {
        adj = new TablaHash<>(20);
        vertices = new ListaDoblementeEnlazadas<>();
    }

    public void addVertex(T vertex) {
        if (!adj.containsKey(vertex)) {
            adj.put(vertex, new ListaDoblementeEnlazadas<>());
            vertices.addLast(vertex);
        }
    }

    public void addEdge(T from, T to, int peso) {
        addVertex(from);
        addVertex(to);
        // Obtener lista de adyacencia de 'from'
        ListaDoblementeEnlazadas<Arista<T>> edgesFrom = adj.get(from);
        // Verificar si ya existe la arista (opcional)
        edgesFrom.addLast(new Arista<>(to, peso));
    }

    public ListaDoblementeEnlazadas<Arista<T>> getEdges(T vertex) {
        return adj.get(vertex);
    }

    public ListaDoblementeEnlazadas<T> getVertices() {
        return vertices;
    }

    public boolean containsVertex(T vertex) {
        return adj.containsKey(vertex);
    }
}