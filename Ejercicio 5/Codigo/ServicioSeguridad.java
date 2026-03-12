import java.util.ArrayList;
import java.util.List;

public class ServicioSeguridad {
    private String codigoServicio;
    private String fechaInicio;
    private int duracionDias;
    private EmpresaContratante empresaContratante; // Agregación
    private List<Guardia> guardias; // Agregación
    private List<Turno> turnos; // Composición

    public ServicioSeguridad(String codigoServicio, String fechaInicio, int duracionDias, EmpresaContratante empresaContratante) {
        this.codigoServicio = codigoServicio;
        this.fechaInicio = fechaInicio;
        this.duracionDias = duracionDias;
        this.empresaContratante = empresaContratante;
        this.guardias = new ArrayList<>();
        this.turnos = new ArrayList<>();
    }

    public String getCodigoServicio() { return codigoServicio; }
    public String getFechaInicio() { return fechaInicio; }
    public int getDuracionDias() { return duracionDias; }
    public EmpresaContratante getEmpresaContratante() { return empresaContratante; }
    public List<Guardia> getGuardias() { return new ArrayList<>(guardias); }
    public List<Turno> getTurnos() { return new ArrayList<>(turnos); }

    public void setCodigoServicio(String codigoServicio) { this.codigoServicio = codigoServicio; }
    public void setFechaInicio(String fechaInicio) { this.fechaInicio = fechaInicio; }
    public void setDuracionDias(int duracionDias) { 
        if (duracionDias > 0) this.duracionDias = duracionDias; 
    }
    public void setEmpresaContratante(EmpresaContratante empresaContratante) { this.empresaContratante = empresaContratante; }

    public void agregarGuardia(Guardia guardia) {
        if (guardia != null && !guardias.contains(guardia)) {
            guardias.add(guardia);
        }
    }

    public void eliminarGuardia(Guardia guardia) {
        guardias.remove(guardia);
    }

    public void agregarTurno(String fecha, String horaInicio, String horaFin, Guardia guardiaAsignado) {
        turnos.add(new Turno(fecha, horaInicio, horaFin, guardiaAsignado));
    }

    public void agregarTurno(Turno turno) {
        if (turno != null && !turnos.contains(turno)) {
            turnos.add(turno);
        }
    }

    public void eliminarTodosLosTurnos() {
        turnos.clear();
    }

    @Override
    public String toString() {
        return "ServicioSeguridad{codigo='" + codigoServicio + "', fechaInicio='" + fechaInicio + 
               "', duracion=" + duracionDias + " días, empresa=" + 
               (empresaContratante != null ? empresaContratante.getNombre() : "Sin empresa") +
               ", guardias=" + guardias.size() + ", turnos=" + turnos.size() + "}";
    }
}
