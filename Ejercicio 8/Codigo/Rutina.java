import java.util.ArrayList;
import java.util.List;

public class Rutina {
    private String nombre;
    private int frecuenciaDias; // Cada cuántos días se realiza
    private List<Ejercicio> ejercicios; // Composición

    public Rutina(String nombre, int frecuenciaDias) {
        this.nombre = nombre;
        this.frecuenciaDias = frecuenciaDias;
        this.ejercicios = new ArrayList<>();
    }

    public String getNombre() { return nombre; }
    public int getFrecuenciaDias() { return frecuenciaDias; }
    public List<Ejercicio> getEjercicios() { return new ArrayList<>(ejercicios); }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setFrecuenciaDias(int frecuenciaDias) { 
        if (frecuenciaDias > 0) this.frecuenciaDias = frecuenciaDias; 
    }

    public void agregarEjercicio(Ejercicio ejercicio) {
        if (ejercicio != null && !ejercicios.contains(ejercicio)) {
            ejercicios.add(ejercicio);
        }
    }

    public void eliminarEjercicio(Ejercicio ejercicio) {
        ejercicios.remove(ejercicio);
    }

    public void eliminarTodosLosEjercicios() {
        ejercicios.clear();
    }

    @Override
    public String toString() {
        return "Rutina{nombre='" + nombre + "', frecuencia=" + frecuenciaDias + " días, ejercicios=" + ejercicios.size() + "}";
    }
}
