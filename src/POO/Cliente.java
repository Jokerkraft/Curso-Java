package POO;

public class Cliente {
    private String nombre;
    private String apellido;

    // Constructor que inicializa todos los valores
    public Cliente(String nombre, String apellido) {
        this.nombre = nombre;
        this.apellido = apellido;
    }

    // Métodos Getter
    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }
}
