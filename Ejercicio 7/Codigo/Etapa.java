import java.util.ArrayList;
import java.util.List;

public class Etapa {
    private String nombre;
    private String fechaInicio;
    private String fechaFin;
    private List<Actividad> actividades; // Composición

    public Etapa(String nombre, String fechaInicio, String fechaFin) {
        this.nombre = nombre;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.actividades = new ArrayList<>();
    }

    public String getNombre() { return nombre; }
    public String getFechaInicio() { return fechaInicio; }
    public String getFechaFin() { return fechaFin; }
    public List<Actividad> getActividades() { return new ArrayList<>(actividades); }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setFechaInicio(String fechaInicio) { this.fechaInicio = fechaInicio; }
    public void setFechaFin(String fechaFin) { this.fechaFin = fechaFin; }

    public void agregarActividad(String nombre, int duracionDiasEstimada, String responsable) {
        actividades.add(new Actividad(nombre, duracionDiasEstimada, responsable));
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
        return "Etapa{nombre='" + nombre + "', fechaInicio='" + fechaInicio + "', fechaFin='" + fechaFin + 
               "', actividades=" + actividades.size() + "}";
    }
}
