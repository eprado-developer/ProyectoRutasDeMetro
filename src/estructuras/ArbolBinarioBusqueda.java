package estructuras;

public class ArbolBinarioBusqueda<K extends Comparable<K>, V> {
    private Nodo raiz;
    private int tamano;

    private class Nodo {
        K llave;
        V valor;
        Nodo izquierda, derecha;
        Nodo(K llave, V valor) { this.llave = llave; this.valor = valor; }
    }

    public void insert(K llave, V valor) {
        raiz = insertRec(raiz, llave, valor);
    }

    private Nodo insertRec(Nodo nodo, K llave, V valor) {
        if (nodo == null) {
            tamano++;
            return new Nodo(llave, valor);
        }
        int cmp = llave.compareTo(nodo.llave);
        if (cmp < 0) nodo.izquierda = insertRec(nodo.izquierda, llave, valor);
        else if (cmp > 0) nodo.derecha = insertRec(nodo.derecha, llave, valor);
        else nodo.valor = valor;
        return nodo;
    }

    public V search(K llave) {
        Nodo nodo = searchRec(raiz, llave);
        return nodo == null ? null : nodo.valor;
    }

    private Nodo searchRec(Nodo nodo, K llave) {
        if (nodo == null) return null;
        int cmp = llave.compareTo(nodo.llave);
        if (cmp < 0) return searchRec(nodo.izquierda, llave);
        if (cmp > 0) return searchRec(nodo.derecha, llave);
        return nodo;
    }

    public ListaDoblementeEnlazadas<K> inOrderKeys() {
        ListaDoblementeEnlazadas<K> lista = new ListaDoblementeEnlazadas<>();
        inOrderRec(raiz, lista);
        return lista;
    }

    private void inOrderRec(Nodo node, ListaDoblementeEnlazadas<K> lista) {
        if (node != null) {
            inOrderRec(node.izquierda, lista);
            lista.addLast(node.llave);
            inOrderRec(node.derecha, lista);
        }
    }

    public int size() { return tamano; }
}