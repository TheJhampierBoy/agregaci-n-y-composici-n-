public class Actividad {
    private String horaInicio;
    private int duracionMinutos;
    private String responsable;
    private String descripcion;

    public Actividad(String horaInicio, int duracionMinutos, String responsable, String descripcion) {
        this.horaInicio = horaInicio;
        this.duracionMinutos = duracionMinutos;
        this.responsable = responsable;
        this.descripcion = descripcion;
    }

    // Getters
    public String getHoraInicio() {
        return horaInicio;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public String getResponsable() {
        return responsable;
    }

    public String getDescripcion() {
        return descripcion;
    }

    // Setters
    public void setHoraInicio(String horaInicio) {
        this.horaInicio = horaInicio;
    }

    public void setDuracionMinutos(int duracionMinutos) {
        if (duracionMinutos > 0) {
            this.duracionMinutos = duracionMinutos;
        }
    }

    public void setResponsable(String responsable) {
        this.responsable = responsable;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        return "Actividad{" +
                "horaInicio='" + horaInicio + '\'' +
                ", duracionMinutos=" + duracionMinutos +
                ", responsable='" + responsable + '\'' +
                ", descripcion='" + descripcion + '\'' +
                '}';
    }
}
