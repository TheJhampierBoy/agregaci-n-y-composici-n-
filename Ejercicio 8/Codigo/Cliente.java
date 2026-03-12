import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private String nombre;
    private String documento;
    private String telefono;
    private String email;
    private List<Entrenador> entrenadores; // Agregación
    private List<PlanEntrenamiento> planes; // Composición

    public Cliente(String nombre, String documento, String telefono, String email) {
        this.nombre = nombre;
        this.documento = documento;
        this.telefono = telefono;
        this.email = email;
        this.entrenadores = new ArrayList<>();
        this.planes = new ArrayList<>();
    }

    public String getNombre() { return nombre; }
    public String getDocumento() { return documento; }
    public String getTelefono() { return telefono; }
    public String getEmail() { return email; }
    public List<Entrenador> getEntrenadores() { return new ArrayList<>(entrenadores); }
    public List<PlanEntrenamiento> getPlanes() { return new ArrayList<>(planes); }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setDocumento(String documento) { this.documento = documento; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public void setEmail(String email) { this.email = email; }

    public void agregarEntrenador(Entrenador entrenador) {
        if (entrenador != null && !entrenadores.contains(entrenador)) {
            entrenadores.add(entrenador);
        }
    }

    public void eliminarEntrenador(Entrenador entrenador) {
        entrenadores.remove(entrenador);
    }

    public void agregarPlan(PlanEntrenamiento plan) {
        if (plan != null && !planes.contains(plan)) {
            planes.add(plan);
        }
    }

    public void eliminarPlan(PlanEntrenamiento plan) {
        if (planes.remove(plan)) {
            plan.eliminarTodasLasRutinas();
        }
    }

    public void eliminarTodosLosPlanes() {
        for (PlanEntrenamiento plan : planes) {
            plan.eliminarTodasLasRutinas();
        }
        planes.clear();
    }

    @Override
    public String toString() {
        return "Cliente{nombre='" + nombre + "', documento='" + documento + "', telefono='" + telefono + "'}";
    }
}
