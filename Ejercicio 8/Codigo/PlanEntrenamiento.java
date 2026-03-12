import java.util.ArrayList;
import java.util.List;

public class PlanEntrenamiento {
    private String nombre;
    private String fechaInicio;
    private int duracionMeses;
    private List<Rutina> rutinas; // Composición

    public PlanEntrenamiento(String nombre, String fechaInicio, int duracionMeses) {
        this.nombre = nombre;
        this.fechaInicio = fechaInicio;
        this.duracionMeses = duracionMeses;
        this.rutinas = new ArrayList<>();
    }

    public String getNombre() { return nombre; }
    public String getFechaInicio() { return fechaInicio; }
    public int getDuracionMeses() { return duracionMeses; }
    public List<Rutina> getRutinas() { return new ArrayList<>(rutinas); }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setFechaInicio(String fechaInicio) { this.fechaInicio = fechaInicio; }
    public void setDuracionMeses(int duracionMeses) { 
        if (duracionMeses > 0) this.duracionMeses = duracionMeses; 
    }

    public void agregarRutina(Rutina rutina) {
        if (rutina != null && !rutinas.contains(rutina)) {
            rutinas.add(rutina);
        }
    }

    public void eliminarRutina(Rutina rutina) {
        if (rutinas.remove(rutina)) {
            rutina.eliminarTodosLosEjercicios();
        }
    }

    public void eliminarTodasLasRutinas() {
        for (Rutina rutina : rutinas) {
            rutina.eliminarTodosLosEjercicios();
        }
        rutinas.clear();
    }

    @Override
    public String toString() {
        return "PlanEntrenamiento{nombre='" + nombre + "', fechaInicio='" + fechaInicio + 
               "', duracion=" + duracionMeses + " meses, rutinas=" + rutinas.size() + "}";
    }
}
