
public class Conductor {

    private int id;
    private String nombre;
    private String telefono;
    private String vehiculo;
    private String placas;
    private String estado;

    public Conductor(int id, String nombre, String telefono,
                     String vehiculo, String placas) {

        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
        this.vehiculo = vehiculo;
        this.placas = placas;
        this.estado = "Desconectado";
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void mostrarDatos() {
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Telefono: " + telefono);
        System.out.println("Vehiculo: " + vehiculo);
        System.out.println("Placas: " + placas);
        System.out.println("Estado: " + estado);
    }
}
