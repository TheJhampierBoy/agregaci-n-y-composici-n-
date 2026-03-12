import java.util.ArrayList;
import java.util.List;

public class Paciente {
    private String nombre;
    private String documento;
    private String telefono;
    private List<Tratamiento> tratamientos; // Agregación

    public Paciente(String nombre, String documento, String telefono) {
        this.nombre = nombre;
        this.documento = documento;
        this.telefono = telefono;
        this.tratamientos = new ArrayList<>();
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public String getDocumento() {
        return documento;
    }

    public String getTelefono() {
        return telefono;
    }

    public List<Tratamiento> getTratamientos() {
        return new ArrayList<>(tratamientos); // Retorna copia para proteger encapsulación
    }

    // Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    // Métodos de gestión de tratamientos
    public void agregarTratamiento(Tratamiento tratamiento) {
        if (tratamiento != null && !tratamientos.contains(tratamiento)) {
            tratamientos.add(tratamiento);
        }
    }

    public void eliminarTratamiento(Tratamiento tratamiento) {
        if (tratamientos.remove(tratamiento)) {
            // Composición: si se elimina el tratamiento, mueren sus sesiones
            tratamiento.eliminarTodasLasSesiones();
        }
    }

    @Override
    public String toString() {
        return "Paciente{" +
                "nombre='" + nombre + '\'' +
                ", documento='" + documento + '\'' +
                ", telefono='" + telefono + '\'' +
                ", cantidadTratamientos=" + tratamientos.size() +
                '}';
    }
}
