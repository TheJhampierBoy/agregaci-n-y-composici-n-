import java.util.ArrayList;
import java.util.List;

public class ProyectoObra {
    private String nombre;
    private String ubicacion;
    private double presupuesto;
    private List<Ingeniero> ingenieros; // Agregación
    private List<Etapa> etapas; // Composición

    public ProyectoObra(String nombre, String ubicacion, double presupuesto) {
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.presupuesto = presupuesto;
        this.ingenieros = new ArrayList<>();
        this.etapas = new ArrayList<>();
    }

    public String getNombre() { return nombre; }
    public String getUbicacion() { return ubicacion; }
    public double getPresupuesto() { return presupuesto; }
    public List<Ingeniero> getIngenieros() { return new ArrayList<>(ingenieros); }
    public List<Etapa> getEtapas() { return new ArrayList<>(etapas); }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }
    public void setPresupuesto(double presupuesto) { 
        if (presupuesto >= 0) this.presupuesto = presupuesto; 
    }

    public void agregarIngeniero(Ingeniero ingeniero) {
        if (ingeniero != null && !ingenieros.contains(ingeniero)) {
            ingenieros.add(ingeniero);
        }
    }

    public void eliminarIngeniero(Ingeniero ingeniero) {
        ingenieros.remove(ingeniero);
    }

    public void agregarEtapa(String nombre, String fechaInicio, String fechaFin) {
        etapas.add(new Etapa(nombre, fechaInicio, fechaFin));
    }

    public void agregarEtapa(Etapa etapa) {
        if (etapa != null && !etapas.contains(etapa)) {
            etapas.add(etapa);
        }
    }

    public void eliminarEtapa(Etapa etapa) {
        if (etapas.remove(etapa)) {
            etapa.eliminarTodasLasActividades();
        }
    }

    public void eliminarTodasLasEtapas() {
        for (Etapa etapa : etapas) {
            etapa.eliminarTodasLasActividades();
        }
        etapas.clear();
    }

    @Override
    public String toString() {
        return "ProyectoObra{nombre='" + nombre + "', ubicacion='" + ubicacion + "', presupuesto=" + presupuesto +
               ", ingenieros=" + ingenieros.size() + ", etapas=" + etapas.size() + "}";
    }
}
