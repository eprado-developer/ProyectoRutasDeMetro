import ui.ConsoleMenu;
import servicio.ServicioMetro;

public class Main {
    public static void main(String[] args) {
        ServicioMetro servicio = new ServicioMetro();
        ConsoleMenu menu = new ConsoleMenu(servicio);
        menu.mostrar();
    }
}