package servicio;

import modelo.*;
import estructuras.*;

import java.io.*;

public class ServicioMetro {
    private Grafo<Estacion> grafoMetro;
    private ArbolBinarioBusqueda<String, LineaMetro> catalogoLineas;
    private TablaHash<String, Pasajero> registroPasajeros;
    private Cola<Pasajero> colaAnden;
    private Pila<ConsultaRuta> historialRutas;

    public ServicioMetro() {
        grafoMetro = new Grafo<>();
        catalogoLineas = new ArbolBinarioBusqueda<>();
        registroPasajeros = new TablaHash<>(20);
        colaAnden = new Cola<>();
        historialRutas = new Pila<>();
        cargarDatosDemo();
    }

    private void cargarDatosDemo() {
        // Estaciones demo
        Estacion e1 = new Estacion("EstacionCentral");
        Estacion e2 = new Estacion("EstacionNorte");
        Estacion e3 = new Estacion("EstacionSur");
        Estacion e4 = new Estacion("EstacionEste");
        Estacion e5 = new Estacion("EstacionOeste");

        // Conectar grafo (bidireccional)
        grafoMetro.addVertex(e1);
        grafoMetro.addVertex(e2);
        grafoMetro.addVertex(e3);
        grafoMetro.addVertex(e4);
        grafoMetro.addVertex(e5);
        grafoMetro.addEdge(e1, e2, 5);
        grafoMetro.addEdge(e2, e1, 5);
        grafoMetro.addEdge(e1, e3, 7);
        grafoMetro.addEdge(e3, e1, 7);
        grafoMetro.addEdge(e2, e4, 3);
        grafoMetro.addEdge(e4, e2, 3);
        grafoMetro.addEdge(e2, e5, 4);
        grafoMetro.addEdge(e5, e2, 4);
        grafoMetro.addEdge(e3, e5, 6);
        grafoMetro.addEdge(e5, e3, 6);

        // Línea demo
        LineaMetro lineaNorte = new LineaMetro("L1", "Línea Norte");
        lineaNorte.agregarEstacion(e1);
        lineaNorte.agregarEstacion(e2);
        lineaNorte.agregarEstacion(e4);
        catalogoLineas.insert("L1", lineaNorte);

        // Pasajeros demo (crear colisión hash a propósito con id "P1" y "P21" mismo bucket)
        Pasajero p1 = new Pasajero("P1", "Ana", e1);
        Pasajero p2 = new Pasajero("P2", "Luis", e2);
        Pasajero p3 = new Pasajero("P21", "Carlos", e3); // colisionará con P1 si capacity=20
        registroPasajeros.put(p1.getIdPasajero(), p1);
        registroPasajeros.put(p2.getIdPasajero(), p2);
        registroPasajeros.put(p3.getIdPasajero(), p3);

        // Encolar pasajeros demo
        colaAnden.EnCola(p1);
        colaAnden.EnCola(p2);
    }

    public Estacion buscarEstacionPorNombre(String nombre) {
        ListaDoblementeEnlazadas<Estacion> vertices = grafoMetro.getVertices();
        for (int i = 0; i < vertices.size(); i++) {
            Estacion e = vertices.get(i);
            if (e.getNombre().equalsIgnoreCase(nombre))
                return e;
        }
        return null;
    }

    public RutaResult calcularRuta(Estacion origen, Estacion destino) throws StationNotFoundException {
        if (!grafoMetro.containsVertex(origen) || !grafoMetro.containsVertex(destino))
            throw new StationNotFoundException("Estación no existe en el grafo");

        // Dijkstra manual usando cola simple O(V^2)
        TablaHash<Estacion, Integer> dist = new TablaHash<>(20);
        TablaHash<Estacion, Estacion> prev = new TablaHash<>(20);
        ListaDoblementeEnlazadas<Estacion> vertices = grafoMetro.getVertices();
        ListaDoblementeEnlazadas<Estacion> noVisitados = new ListaDoblementeEnlazadas<>();

        // Inicializar
        for (int i = 0; i < vertices.size(); i++) {
            Estacion v = vertices.get(i);
            dist.put(v, Integer.MAX_VALUE);
            prev.put(v, null);
            noVisitados.addLast(v);
        }
        dist.put(origen, 0);

        while (!noVisitados.isEmpty()) {
            // Encontrar vértice con distancia mínima
            Estacion u = null;
            int minDist = Integer.MAX_VALUE;
            for (int i = 0; i < noVisitados.size(); i++) {
                Estacion v = noVisitados.get(i);
                int d = dist.get(v);
                if (d < minDist) {
                    minDist = d;
                    u = v;
                }
            }
            if (u == null) break;
            // Eliminar u de noVisitados (búsqueda y remoción manual)
            for (int i = 0; i < noVisitados.size(); i++) {
                if (noVisitados.get(i).equals(u)) {
                    // remover por índice
                    // No hay remove(index) en DoubleLinkedList, implementamos aux
                    noVisitados = removeAtIndex(noVisitados, i);
                    break;
                }
            }
            if (u.equals(destino)) break;

            ListaDoblementeEnlazadas<Arista<Estacion>> edges = grafoMetro.getEdges(u);
            if (edges != null) {
                for (int i = 0; i < edges.size(); i++) {
                    Arista<Estacion> edge = edges.get(i);
                    Estacion v = edge.getDestino();
                    int peso = edge.getPeso();
                    int alt = dist.get(u) + peso;
                    if (alt < dist.get(v)) {
                        dist.put(v, alt);
                        prev.put(v, u);
                    }
                }
            }
        }

        // Reconstruir camino
        ListaDoblementeEnlazadas<Estacion> path = new ListaDoblementeEnlazadas<>();
        Estacion step = destino;
        if (prev.get(step) == null && !step.equals(origen))
            throw new StationNotFoundException("No hay ruta entre las estaciones");
        while (step != null) {
            path.addFirst(step);
            step = prev.get(step);
        }
        int tiempo = dist.get(destino);
        RutaResult result = new RutaResult(path, tiempo);

        // Apilar en historial
        ConsultaRuta consulta = new ConsultaRuta(origen, destino, tiempo);
        historialRutas.push(consulta);

        return result;
    }

    private ListaDoblementeEnlazadas<Estacion> removeAtIndex(ListaDoblementeEnlazadas<Estacion> list, int index) {
        ListaDoblementeEnlazadas<Estacion> newList = new ListaDoblementeEnlazadas<>();
        for (int i = 0; i < list.size(); i++) {
            if (i != index) newList.addLast(list.get(i));
        }
        return newList;
    }

    public void simularTurno() {
        if (colaAnden.isEmpty()) {
            System.out.println("⚠️ Andén vacío. No hay pasajeros esperando.");
            return;
        }
        Pasajero p = colaAnden.DesCola();
        System.out.println("🚆 Pasajero " + p.getNombre() + " sube al tren.");
        // Simular movimiento a otra estación (por simplicidad, cambia a estación distinta)
        ListaDoblementeEnlazadas<Estacion> vertices = grafoMetro.getVertices();
        for (int i = 0; i < vertices.size(); i++) {
            Estacion e = vertices.get(i);
            if (!e.equals(p.getEstacionActual())) {
                p.setEstacionActual(e);
                break;
            }
        }
        p.incrementarViajes();
        registroPasajeros.put(p.getIdPasajero(), p);
        System.out.println("   Ahora " + p.getNombre() + " está en " + p.getEstacionActual().getNombre());
    }

    public void registrarPasajero(String id, String nombre, Estacion estacion) {
        Pasajero p = new Pasajero(id, nombre, estacion);
        registroPasajeros.put(id, p);
        System.out.println("Pasajero registrado: " + p);
    }

    public void encolarPasajero(String id) {
        Pasajero p = registroPasajeros.get(id);
        if (p == null) {
            System.out.println("❌ Pasajero no encontrado.");
            return;
        }
        colaAnden.EnCola(p);
        System.out.println("Pasajero " + p.getNombre() + " espera en el andén.");
    }

    public void mostrarUltimaConsulta() {
        if (historialRutas.isEmpty()) {
            System.out.println("📭 Historial vacío. Realiza una consulta de ruta primero.");
        } else {
            System.out.println("📌 Última consulta: " + historialRutas.peek());
        }
    }

    public void listarLineasOrdenadas() {
        ListaDoblementeEnlazadas<String> claves = catalogoLineas.inOrderKeys();
        if (claves.size() == 0) {
            System.out.println("No hay líneas registradas.");
            return;
        }
        System.out.println("📚 Líneas de metro (ordenadas por código):");
        for (int i = 0; i < claves.size(); i++) {
            String key = claves.get(i);
            LineaMetro linea = catalogoLineas.search(key);
            System.out.println("   " + linea);
        }
    }

    public void mostrarPasajero(String id) {
        Pasajero p = registroPasajeros.get(id);
        if (p == null) System.out.println("Pasajero no existe.");
        else System.out.println(p);
    }

    // Métodos para Fase 3 (persistencia y GUI)
    public void guardarGrafo(String archivo) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo))) {
            ListaDoblementeEnlazadas<Estacion> vertices = grafoMetro.getVertices();
            // Para evitar duplicados, guardamos cada arista una sola vez (dirección origen->destino)
            // Usamos un conjunto simple con strings "origen|destino"
            TablaHash<String, Boolean> guardadas = new TablaHash<>(50);
            for (int i = 0; i < vertices.size(); i++) {
                Estacion u = vertices.get(i);
                ListaDoblementeEnlazadas<Arista<Estacion>> edges = grafoMetro.getEdges(u);
                if (edges != null) {
                    for (int j = 0; j < edges.size(); j++) {
                        Arista<Estacion> edge = edges.get(j);
                        Estacion v = edge.getDestino();
                        String key = u.getNombre() + "|" + v.getNombre();
                        String reverse = v.getNombre() + "|" + u.getNombre();
                        if (!guardadas.containsKey(key) && !guardadas.containsKey(reverse)) {
                            bw.write(u.getNombre() + " " + v.getNombre() + " " + edge.getPeso());
                            bw.newLine();
                            guardadas.put(key, true);
                        }
                    }
                }
            }
        }
        System.out.println("Grafo guardado en " + archivo);
    }

    public void cargarGrafo(String archivo) throws IOException, StationNotFoundException {
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(" ");
                if (partes.length != 3) continue;
                String nomOri = partes[0];
                String nomDes = partes[1];
                int peso = Integer.parseInt(partes[2]);
                Estacion origen = buscarEstacionPorNombre(nomOri);
                Estacion destino = buscarEstacionPorNombre(nomDes);
                if (origen == null || destino == null)
                    throw new StationNotFoundException("Estación no registrada: " + nomOri + " o " + nomDes);
                grafoMetro.addEdge(origen, destino, peso);
                grafoMetro.addEdge(destino, origen, peso);
            }
        }
        System.out.println("Grafo cargado desde " + archivo);
    }

    public ListaDoblementeEnlazadas<Estacion> listarEstaciones() {
        return grafoMetro.getVertices();
    }
}