public class Turno {
    private String fecha;
    private String horaInicio;
    private String horaFin;
    private Guardia guardiaAsignado;

    public Turno(String fecha, String horaInicio, String horaFin, Guardia guardiaAsignado) {
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.guardiaAsignado = guardiaAsignado;
    }

    public String getFecha() { return fecha; }
    public String getHoraInicio() { return horaInicio; }
    public String getHoraFin() { return horaFin; }
    public Guardia getGuardiaAsignado() { return guardiaAsignado; }

    public void setFecha(String fecha) { this.fecha = fecha; }
    public void setHoraInicio(String horaInicio) { this.horaInicio = horaInicio; }
    public void setHoraFin(String horaFin) { this.horaFin = horaFin; }
    public void setGuardiaAsignado(Guardia guardiaAsignado) { this.guardiaAsignado = guardiaAsignado; }

    @Override
    public String toString() {
        return "Turno{fecha='" + fecha + "', " + horaInicio + "-" + horaFin + 
               ", guardia=" + (guardiaAsignado != null ? guardiaAsignado.getNombre() : "Sin asignar") + "}";
    }
}
