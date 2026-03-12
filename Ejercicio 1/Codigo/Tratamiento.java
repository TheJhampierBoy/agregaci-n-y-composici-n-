import java.util.ArrayList;
import java.util.List;

public class Tratamiento {
    private String fechaInicio;
    private String diagnostico;
    private double costoEstimado;
    private List<Sesion> sesiones; // Composición

    public Tratamiento(String fechaInicio, String diagnostico, double costoEstimado) {
        this.fechaInicio = fechaInicio;
        this.diagnostico = diagnostico;
        this.costoEstimado = costoEstimado;
        this.sesiones = new ArrayList<>();
    }

    // Getters
    public String getFechaInicio() {
        return fechaInicio;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public double getCostoEstimado() {
        return costoEstimado;
    }

    public List<Sesion> getSesiones() {
        return new ArrayList<>(sesiones); // Retorna copia para proteger encapsulación
    }

    // Setters
    public void setFechaInicio(String fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public void setCostoEstimado(double costoEstimado) {
        if (costoEstimado >= 0) {
            this.costoEstimado = costoEstimado;
        }
    }

    // Métodos de gestión de sesiones
    public void agregarSesion(String fecha, String procedimiento) {
        if (fecha != null && procedimiento != null) {
            sesiones.add(new Sesion(fecha, procedimiento));
        }
    }

    public void agregarSesion(Sesion sesion) {
        if (sesion != null && !sesiones.contains(sesion)) {
            sesiones.add(sesion);
        }
    }

    public void eliminarTodasLasSesiones() {
        sesiones.clear();
    }

    @Override
    public String toString() {
        return "Tratamiento{" +
                "fechaInicio='" + fechaInicio + '\'' +
                ", diagnostico='" + diagnostico + '\'' +
                ", costoEstimado=" + costoEstimado +
                ", cantidadSesiones=" + sesiones.size() +
                '}';
    }
}
