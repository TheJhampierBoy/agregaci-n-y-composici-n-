import java.util.ArrayList;
import java.util.List;

public class Entrenador {
    private String nombre;
    private String numeroIdentificacion;
    private String especialidad;
    private String telefono;
    private List<Cliente> clientes; // Agregación

    public Entrenador(String nombre, String numeroIdentificacion, String especialidad, String telefono) {
        this.nombre = nombre;
        this.numeroIdentificacion = numeroIdentificacion;
        this.especialidad = especialidad;
        this.telefono = telefono;
        this.clientes = new ArrayList<>();
    }

    public String getNombre() { return nombre; }
    public String getNumeroIdentificacion() { return numeroIdentificacion; }
    public String getEspecialidad() { return especialidad; }
    public String getTelefono() { return telefono; }
    public List<Cliente> getClientes() { return new ArrayList<>(clientes); }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setNumeroIdentificacion(String numeroIdentificacion) { this.numeroIdentificacion = numeroIdentificacion; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public void agregarCliente(Cliente cliente) {
        if (cliente != null && !clientes.contains(cliente)) {
            clientes.add(cliente);
        }
    }

    public void eliminarCliente(Cliente cliente) {
        clientes.remove(cliente);
    }

    @Override
    public String toString() {
        return "Entrenador{nombre='" + nombre + "', id='" + numeroIdentificacion + "', especialidad='" + especialidad + "'}";
    }
}
