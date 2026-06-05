package estructuras;

public class TablaHash<K, V> {
    private static class Entry<K, V> {
        K key;
        V valor;
        Entry(K key, V value) { this.key = key; this.valor = value; }
    }

    private ListaDoblementeEnlazadas<Entry<K, V>>[] buckets;
    private int capacity;
    private int tamano;

    @SuppressWarnings("unchecked")
    public TablaHash(int capacity) {
        this.capacity = capacity;
        buckets = new ListaDoblementeEnlazadas[capacity];
        for (int i = 0; i < capacity; i++)
            buckets[i] = new ListaDoblementeEnlazadas<>();
        tamano = 0;
    }

    private int hash(K key) {
        return Math.abs(key.hashCode()) % capacity;
    }

    public void put(K llave, V valor) {
        int index = hash(llave);
        ListaDoblementeEnlazadas<Entry<K, V>> bucket = buckets[index];
        // buscar si ya existe
        for (int i = 0; i < bucket.size(); i++) {
            Entry<K, V> entry = bucket.get(i);
            if (entry.key.equals(llave)) {
                entry.valor = valor;
                return;
            }
        }
        bucket.addLast(new Entry<>(llave, valor));
        tamano++;
    }

    public V get(K llave) {
        int index = hash(llave);
        ListaDoblementeEnlazadas<Entry<K, V>> bucket = buckets[index];
        for (int i = 0; i < bucket.size(); i++) {
            Entry<K, V> entry = bucket.get(i);
            if (entry.key.equals(llave))
                return entry.valor;
        }
        return null;
    }

    public boolean containsKey(K llave) {
        return get(llave) != null;
    }

    public int tamano() { return tamano; }

    // Para iterar (usado en guardado de grafo)
    public ListaDoblementeEnlazadas<Entry<K, V>>[] getBuckets() { return buckets; }
}