import java.util.ArrayList;
import java.util.List;

public class OrdenServicio {
    private String numeroOrden;
    private String fecha;
    private String descripcionProblema;
    private Vehiculo vehiculo; // Agregación
    private Mecanico mecanicoAsignado; // Agregación
    private List<Trabajo> trabajos; // Composición

    public OrdenServicio(String numeroOrden, String fecha, String descripcionProblema, Vehiculo vehiculo, Mecanico mecanicoAsignado) {
        this.numeroOrden = numeroOrden;
        this.fecha = fecha;
        this.descripcionProblema = descripcionProblema;
        this.vehiculo = vehiculo;
        this.mecanicoAsignado = mecanicoAsignado;
        this.trabajos = new ArrayList<>();
    }

    // Getters
    public String getNumeroOrden() {
        return numeroOrden;
    }

    public String getFecha() {
        return fecha;
    }

    public String getDescripcionProblema() {
        return descripcionProblema;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public Mecanico getMecanicoAsignado() {
        return mecanicoAsignado;
    }

    public List<Trabajo> getTrabajos() {
        return new ArrayList<>(trabajos);
    }

    // Setters
    public void setNumeroOrden(String numeroOrden) {
        this.numeroOrden = numeroOrden;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public void setDescripcionProblema(String descripcionProblema) {
        this.descripcionProblema = descripcionProblema;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    public void setMecanicoAsignado(Mecanico mecanicoAsignado) {
        this.mecanicoAsignado = mecanicoAsignado;
    }

    // Métodos de gestión de trabajos (Composición)
    public void agregarTrabajo(String descripcion, double costo, String repuestos) {
        trabajos.add(new Trabajo(descripcion, costo, repuestos));
    }

    public void agregarTrabajo(Trabajo trabajo) {
        if (trabajo != null && !trabajos.contains(trabajo)) {
            trabajos.add(trabajo);
        }
    }

    public void eliminarTodosLosTrabajos() {
        trabajos.clear();
    }

    public double calcularCostoTotal() {
        double total = 0;
        for (Trabajo trabajo : trabajos) {
            total += trabajo.getCosto();
        }
        return total;
    }

    @Override
    public String toString() {
        return "OrdenServicio{" +
                "numeroOrden='" + numeroOrden + '\'' +
                ", fecha='" + fecha + '\'' +
                ", descripcionProblema='" + descripcionProblema + '\'' +
                ", vehiculo=" + (vehiculo != null ? vehiculo.getPlaca() : "Sin vehículo") +
                ", mecanicoAsignado=" + (mecanicoAsignado != null ? mecanicoAsignado.getNombre() : "Sin mecánico") +
                ", cantidadTrabajos=" + trabajos.size() +
                ", costoTotal=" + calcularCostoTotal() +
                '}';
    }
}
