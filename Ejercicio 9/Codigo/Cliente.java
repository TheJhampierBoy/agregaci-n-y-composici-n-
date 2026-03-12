import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private String nombre;
    private String documento;
    private String telefono;
    private String email;
    private List<Viaje> viajes; // Agregación

    public Cliente(String nombre, String documento, String telefono, String email) {
        this.nombre = nombre;
        this.documento = documento;
        this.telefono = telefono;
        this.email = email;
        this.viajes = new ArrayList<>();
    }

    public String getNombre() { return nombre; }
    public String getDocumento() { return documento; }
    public String getTelefono() { return telefono; }
    public String getEmail() { return email; }
    public List<Viaje> getViajes() { return new ArrayList<>(viajes); }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setDocumento(String documento) { this.documento = documento; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public void setEmail(String email) { this.email = email; }

    public void agregarViaje(Viaje viaje) {
        if (viaje != null && !viajes.contains(viaje)) {
            viajes.add(viaje);
        }
    }

    public void eliminarViaje(Viaje viaje) {
        if (viajes.remove(viaje)) {
            viaje.eliminarTodo();
        }
    }

    @Override
    public String toString() {
        return "Cliente{nombre='" + nombre + "', documento='" + documento + "', telefono='" + telefono + "'}";
    }
}
