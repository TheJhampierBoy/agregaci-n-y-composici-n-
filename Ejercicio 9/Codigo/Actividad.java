public class Actividad {
    private String nombre;
    private String hora;
    private int duracionHoras;
    private double costo;
    private String ubicacion;

    public Actividad(String nombre, String hora, int duracionHoras, double costo, String ubicacion) {
        this.nombre = nombre;
        this.hora = hora;
        this.duracionHoras = duracionHoras;
        this.costo = costo;
        this.ubicacion = ubicacion;
    }

    public String getNombre() { return nombre; }
    public String getHora() { return hora; }
    public int getDuracionHoras() { return duracionHoras; }
    public double getCosto() { return costo; }
    public String getUbicacion() { return ubicacion; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setHora(String hora) { this.hora = hora; }
    public void setDuracionHoras(int duracionHoras) { 
        if (duracionHoras > 0) this.duracionHoras = duracionHoras; 
    }
    public void setCosto(double costo) { 
        if (costo >= 0) this.costo = costo; 
    }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }

    @Override
    public String toString() {
        return "Actividad{nombre='" + nombre + "', hora=" + hora + ", duracion=" + duracionHoras + "h, costo=" + costo + "}";
    }
}
