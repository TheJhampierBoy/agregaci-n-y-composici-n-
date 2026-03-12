import java.util.ArrayList;
import java.util.List;

public class Curso {
    private String nombre;
    private String codigo;
    private Docente docente; // Agregación
    private List<Estudiante> estudiantes; // Agregación
    private List<Evaluacion> evaluaciones; // Composición

    public Curso(String nombre, String codigo, Docente docente) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.docente = docente;
        this.estudiantes = new ArrayList<>();
        this.evaluaciones = new ArrayList<>();
    }

    public String getNombre() { return nombre; }
    public String getCodigo() { return codigo; }
    public Docente getDocente() { return docente; }
    public List<Estudiante> getEstudiantes() { return new ArrayList<>(estudiantes); }
    public List<Evaluacion> getEvaluaciones() { return new ArrayList<>(evaluaciones); }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public void setDocente(Docente docente) { this.docente = docente; }

    public void agregarEstudiante(Estudiante estudiante) {
        if (estudiante != null && !estudiantes.contains(estudiante)) {
            estudiantes.add(estudiante);
        }
    }

    public void eliminarEstudiante(Estudiante estudiante) {
        estudiantes.remove(estudiante);
    }

    public void agregarEvaluacion(String tipo, String fecha, double porcentaje) {
        evaluaciones.add(new Evaluacion(tipo, fecha, porcentaje));
    }

    public void agregarEvaluacion(Evaluacion evaluacion) {
        if (evaluacion != null && !evaluaciones.contains(evaluacion)) {
            evaluaciones.add(evaluacion);
        }
    }

    public void eliminarTodasLasEvaluaciones() {
        evaluaciones.clear();
    }

    @Override
    public String toString() {
        return "Curso{nombre='" + nombre + "', codigo='" + codigo + 
               "', docente=" + (docente != null ? docente.getNombre() : "Sin docente") +
               ", estudiantes=" + estudiantes.size() + ", evaluaciones=" + evaluaciones.size() + "}";
    }
}
