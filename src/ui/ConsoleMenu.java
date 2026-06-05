package ui;

import modelo.Estacion;
import servicio.ServicioMetro;
import servicio.StationNotFoundException;
import estructuras.ListaDoblementeEnlazadas;

import java.util.Scanner;

public class ConsoleMenu {
    private ServicioMetro servicio;
    private Scanner scanner;

    public ConsoleMenu(ServicioMetro servicio) {
        this.servicio = servicio;
        this.scanner = new Scanner(System.in);
    }

    public void mostrar() {
        int opcion;
        do {
            System.out.println("\n=== SISTEMA DE METRO ===");
            System.out.println("1. Registrar pasajero");
            System.out.println("2. Encolar pasajero en andén");
            System.out.println("3. Calcular ruta más corta");
            System.out.println("4. Simular turno (subir pasajero al tren)");
            System.out.println("5. Mostrar última consulta de ruta");
            System.out.println("6. Listar líneas de metro (ordenadas)");
            System.out.println("7. Mostrar datos de un pasajero");
            System.out.println("8. Guardar grafo en archivo");
            System.out.println("9. Cargar grafo desde archivo");
            System.out.println("10. Abrir interfaz gráfica (Swing)");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1: registrarPasajero(); break;
                case 2: encolarPasajero(); break;
                case 3: calcularRuta(); break;
                case 4: servicio.simularTurno(); break;
                case 5: servicio.mostrarUltimaConsulta(); break;
                case 6: servicio.listarLineasOrdenadas(); break;
                case 7: mostrarPasajero(); break;
                case 8: guardarGrafo(); break;
                case 9: cargarGrafo(); break;
                case 10: abrirGUI(); break;
                case 0: System.out.println("¡Hasta luego!"); break;
                default: System.out.println("Opción inválida");
            }
        } while (opcion != 0);
    }

    private void registrarPasajero() {
        System.out.print("ID: ");
        String id = scanner.nextLine();
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Estación actual (nombre): ");
        String estNom = scanner.nextLine();
        Estacion e = servicio.buscarEstacionPorNombre(estNom);
        if (e == null) {
            System.out.println("Estación no existe. Se usará la Central por defecto.");
            e = servicio.buscarEstacionPorNombre("EstacionCentral");
        }
        servicio.registrarPasajero(id, nombre, e);
    }

    private void encolarPasajero() {
        System.out.print("ID del pasajero: ");
        String id = scanner.nextLine();
        servicio.encolarPasajero(id);
    }

    private void calcularRuta() {
        System.out.print("Origen: ");
        String orig = scanner.nextLine();
        System.out.print("Destino: ");
        String dest = scanner.nextLine();
        Estacion o = servicio.buscarEstacionPorNombre(orig);
        Estacion d = servicio.buscarEstacionPorNombre(dest);
        if (o == null || d == null) {
            System.out.println("❌ Una o ambas estaciones no existen.");
            return;
        }
        try {
            var resultado = servicio.calcularRuta(o, d);
            System.out.println(resultado);
        } catch (StationNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void mostrarPasajero() {
        System.out.print("ID del pasajero: ");
        String id = scanner.nextLine();
        servicio.mostrarPasajero(id);
    }

    private void guardarGrafo() {
        System.out.print("Nombre del archivo (ej. grafo.txt): ");
        String nombre = scanner.nextLine();
        try {
            servicio.guardarGrafo(nombre);
        } catch (Exception e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    private void cargarGrafo() {
        System.out.print("Nombre del archivo: ");
        String nombre = scanner.nextLine();
        try {
            servicio.cargarGrafo(nombre);
        } catch (Exception e) {
            System.out.println("Error al cargar: " + e.getMessage());
        }
    }

    private void abrirGUI() {
        javax.swing.SwingUtilities.invokeLater(() -> new MetroGUI(servicio));
    }
}