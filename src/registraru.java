import java.util.HashMap;
import java.util.Scanner;

public class registraru {

    static Scanner sc = new Scanner(System.in);
    static HashMap<Integer, Usuario> usuarios = new HashMap<>();

    public static void main(String[] args) {
        int opcion;

        do {
            System.out.println("\n USUARIOS ");
            System.out.println("1. Registrar usuario");
            System.out.println("2. Buscar usuario");
            System.out.println("3. Mostrar usuarios");
            System.out.println("4. Modificar usuario");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    registrarUsuario();
                    break;
                case 2:
                    buscarUsuario();
                    break;
                case 3:
                    mostrarUsuarios();
                    break;
                case 4:
                    modificarUsuario();
                    break;
                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opcion no valida");
            }

        } while (opcion != 0);
    }

    static void registrarUsuario() {
        System.out.print("Ingrese ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (usuarios.containsKey(id)) {
            System.out.println("El ID ya esta registrado.");
            return;
        }

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Telefono: ");
        String telefono = sc.nextLine();

        System.out.print("Correo: ");
        String correo = sc.nextLine();

        Usuario nuevo = new Usuario(id, nombre, telefono, correo);
        usuarios.put(id, nuevo);

        System.out.println("Usuario registrado correctamente.");
    }

    static void buscarUsuario() {
        System.out.print("Ingrese el ID del usuario: ");
        int id = sc.nextInt();

        Usuario usuario = usuarios.get(id);

        if (usuario != null) {
            usuario.mostrarDatos();
        } else {
            System.out.println("Usuario no encontrado.");
        }
    }

    static void mostrarUsuarios() {
        if (usuarios.isEmpty()) {
            System.out.println("No hay usuarios registrados.");
            return;
        }

        for (Usuario usuario : usuarios.values()) {
            System.out.println("--------------------");
            usuario.mostrarDatos();
        }
    }

    static void modificarUsuario() {
        System.out.print("Ingrese el ID del usuario: ");
        int id = sc.nextInt();
        sc.nextLine();

        Usuario usuario = usuarios.get(id);

        if (usuario == null) {
            System.out.println("Usuario no encontrado.");
            return;
        }

        System.out.print("Nuevo nombre: ");
        usuario.nombre = sc.nextLine();

        System.out.print("Nuevo telefono: ");
        usuario.telefono = sc.nextLine();

        System.out.print("Nuevo correo: ");
        usuario.correo = sc.nextLine();

        System.out.println("Usuario modificado correctamente.");
    }
}