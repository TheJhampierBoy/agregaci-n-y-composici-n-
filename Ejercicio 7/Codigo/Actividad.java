public class Actividad {
    private String nombre;
    private int duracionDiasEstimada;
    private String responsable;

    public Actividad(String nombre, int duracionDiasEstimada, String responsable) {
        this.nombre = nombre;
        this.duracionDiasEstimada = duracionDiasEstimada;
        this.responsable = responsable;
    }

    public String getNombre() { return nombre; }
    public int getDuracionDiasEstimada() { return duracionDiasEstimada; }
    public String getResponsable() { return responsable; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setDuracionDiasEstimada(int duracionDiasEstimada) { 
        if (duracionDiasEstimada > 0) this.duracionDiasEstimada = duracionDiasEstimada; 
    }
    public void setResponsable(String responsable) { this.responsable = responsable; }

    @Override
    public String toString() {
        return "Actividad{nombre='" + nombre + "', duracion=" + duracionDiasEstimada + " días, responsable='" + responsable + "'}";
    }
}
