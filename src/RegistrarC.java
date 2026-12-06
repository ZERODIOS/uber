
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class RegistrarC {

    static Scanner sc = new Scanner(System.in);

    static HashMap<Integer, Conductor> conductores = new HashMap<>();

    static Queue<Conductor> disponibles = new LinkedList<>();

    static Conductor conductorOcupado = null;

    public static void main(String[] args) {

        int opcion;

        do {
            System.out.println("\n===== ADMINISTRACION DE CONDUCTORES =====");
            System.out.println("1. Registrar conductor");
            System.out.println("2. Buscar conductor");
            System.out.println("3. Mostrar conductores");
            System.out.println("4. Conectar conductor");
            System.out.println("5. Desconectar conductor");
            System.out.println("6. Mostrar disponibles");
            System.out.println("7. Asignar conductor");
            System.out.println("8. Finalizar viaje");
            System.out.println("0. Salir");

            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    registrarConductor();
                    break;

                case 2:
                    buscarConductor();
                    break;

                case 3:
                    mostrarConductores();
                    break;

                case 4:
                    conectarConductor();
                    break;

                case 5:
                    desconectarConductor();
                    break;

                case 6:
                    mostrarDisponibles();
                    break;

                case 7:
                    asignarConductor();
                    break;

                case 8:
                    finalizarViaje();
                    break;

                case 0:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 0);
    }

    // Registrar conductor
    static void registrarConductor() {

        System.out.print("ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (conductores.containsKey(id)) {
            System.out.println("El ID ya existe.");
            return;
        }

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Telefono: ");
        String telefono = sc.nextLine();

        System.out.print("Vehiculo: ");
        String vehiculo = sc.nextLine();

        System.out.print("Placas: ");
        String placas = sc.nextLine();

        Conductor nuevo = new Conductor(
                id, nombre, telefono, vehiculo, placas
        );

        conductores.put(id, nuevo);

        System.out.println("Conductor registrado correctamente.");
    }

    // Buscar conductor
    static void buscarConductor() {

        System.out.print("Ingrese ID: ");
        int id = sc.nextInt();

        Conductor c = conductores.get(id);

        if (c != null) {
            c.mostrarDatos();
        } else {
            System.out.println("Conductor no encontrado.");
        }
    }

    // Mostrar todos los conductores
    static void mostrarConductores() {

        if (conductores.isEmpty()) {
            System.out.println("No hay conductores registrados.");
            return;
        }

        for (Conductor c : conductores.values()) {
            System.out.println("--------------------");
            c.mostrarDatos();
        }
    }

    // Conectar conductor
    static void conectarConductor() {

        System.out.print("Ingrese ID: ");
        int id = sc.nextInt();

        Conductor c = conductores.get(id);

        if (c == null) {
            System.out.println("Conductor no encontrado.");
            return;
        }

        if (!c.getEstado().equals("Desconectado")) {
            System.out.println("El conductor no esta desconectado.");
            return;
        }

        c.setEstado("Disponible");
        disponibles.offer(c);

        System.out.println("Conductor conectado.");
    }

    // Desconectar conductor
    static void desconectarConductor() {

        System.out.print("Ingrese ID: ");
        int id = sc.nextInt();

        Conductor c = conductores.get(id);

        if (c == null) {
            System.out.println("Conductor no encontrado.");
            return;
        }

        if (c.getEstado().equals("Ocupado")) {
            System.out.println("No se puede desconectar, esta ocupado.");
            return;
        }

        if (c.getEstado().equals("Desconectado")) {
            System.out.println("El conductor ya esta desconectado.");
            return;
        }

        disponibles.remove(c);
        c.setEstado("Desconectado");

        System.out.println("Conductor desconectado.");
    }

    // Mostrar conductores disponibles
    static void mostrarDisponibles() {

        if (disponibles.isEmpty()) {
            System.out.println("No hay conductores disponibles.");
            return;
        }

        System.out.println("\n===== CONDUCTORES DISPONIBLES =====");

        for (Conductor c : disponibles) {
            System.out.println("ID: " + c.getId()
                    + " | Nombre: " + c.getNombre());
        }

        System.out.println("Total: " + disponibles.size());
    }

    // Asignar conductor de la cola
    static void asignarConductor() {

        if (conductorOcupado != null) {
            System.out.println("Ya hay un conductor ocupado en esta prueba.");
            return;
        }

        Conductor c = disponibles.poll();

        if (c == null) {
            System.out.println("No hay conductores disponibles.");
            return;
        }

        c.setEstado("Ocupado");
        conductorOcupado = c;

        System.out.println("\nConductor asignado:");
        c.mostrarDatos();
    }

    // Finalizar viaje de prueba
    static void finalizarViaje() {

        if (conductorOcupado == null) {
            System.out.println("No hay un conductor ocupado.");
            return;
        }

        conductorOcupado.setEstado("Disponible");
        disponibles.offer(conductorOcupado);

        System.out.println("El conductor "
                + conductorOcupado.getNombre()
                + " regreso al final de la cola.");

        conductorOcupado = null;
    }
}
