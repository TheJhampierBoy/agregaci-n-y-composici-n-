import java.util.ArrayList;
import java.util.List;

public class Evento {
    private String nombre;
    private String fecha;
    private String lugar;
    private Cliente cliente; // Agregación
    private List<Proveedor> proveedores; // Agregación
    private List<Actividad> actividades; // Composición

    public Evento(String nombre, String fecha, String lugar, Cliente cliente) {
        this.nombre = nombre;
        this.fecha = fecha;
        this.lugar = lugar;
        this.cliente = cliente;
        this.proveedores = new ArrayList<>();
        this.actividades = new ArrayList<>();
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public String getFecha() {
        return fecha;
    }

    public String getLugar() {
        return lugar;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public List<Proveedor> getProveedores() {
        return new ArrayList<>(proveedores);
    }

    public List<Actividad> getActividades() {
        return new ArrayList<>(actividades);
    }

    // Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public void setLugar(String lugar) {
        this.lugar = lugar;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    // Métodos de gestión de proveedores (Agregación)
    public void agregarProveedor(Proveedor proveedor) {
        if (proveedor != null && !proveedores.contains(proveedor)) {
            proveedores.add(proveedor);
        }
    }

    public void eliminarProveedor(Proveedor proveedor) {
        proveedores.remove(proveedor);
    }

    // Métodos de gestión de actividades (Composición)
    public void agregarActividad(String horaInicio, int duracionMinutos, String responsable, String descripcion) {
        actividades.add(new Actividad(horaInicio, duracionMinutos, responsable, descripcion));
    }

    public void agregarActividad(Actividad actividad) {
        if (actividad != null && !actividades.contains(actividad)) {
            actividades.add(actividad);
        }
    }

    public void eliminarTodasLasActividades() {
        actividades.clear();
    }

    @Override
    public String toString() {
        return "Evento{" +
                "nombre='" + nombre + '\'' +
                ", fecha='" + fecha + '\'' +
                ", lugar='" + lugar + '\'' +
                ", cliente=" + (cliente != null ? cliente.getNombre() : "Sin cliente") +
                ", cantidadProveedores=" + proveedores.size() +
                ", cantidadActividades=" + actividades.size() +
                '}';
    }
}
