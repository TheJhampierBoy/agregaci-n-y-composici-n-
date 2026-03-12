public class ReservaHotel {
    private String nombreHotel;
    private String fechaEntrada;
    private String fechaSalida;
    private double costoNoche;
    private int numeroHabitacion;
    private String tipoHabitacion;

    public ReservaHotel(String nombreHotel, String fechaEntrada, String fechaSalida, double costoNoche, int numeroHabitacion, String tipoHabitacion) {
        this.nombreHotel = nombreHotel;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.costoNoche = costoNoche;
        this.numeroHabitacion = numeroHabitacion;
        this.tipoHabitacion = tipoHabitacion;
    }

    public String getNombreHotel() { return nombreHotel; }
    public String getFechaEntrada() { return fechaEntrada; }
    public String getFechaSalida() { return fechaSalida; }
    public double getCostoNoche() { return costoNoche; }
    public int getNumeroHabitacion() { return numeroHabitacion; }
    public String getTipoHabitacion() { return tipoHabitacion; }

    public void setNombreHotel(String nombreHotel) { this.nombreHotel = nombreHotel; }
    public void setFechaEntrada(String fechaEntrada) { this.fechaEntrada = fechaEntrada; }
    public void setFechaSalida(String fechaSalida) { this.fechaSalida = fechaSalida; }
    public void setCostoNoche(double costoNoche) { 
        if (costoNoche >= 0) this.costoNoche = costoNoche; 
    }
    public void setNumeroHabitacion(int numeroHabitacion) { this.numeroHabitacion = numeroHabitacion; }
    public void setTipoHabitacion(String tipoHabitacion) { this.tipoHabitacion = tipoHabitacion; }

    @Override
    public String toString() {
        return "ReservaHotel{hotel='" + nombreHotel + "', entrada='" + fechaEntrada + "', salida='" + fechaSalida + 
               "', habitacion=" + numeroHabitacion + " (" + tipoHabitacion + ")}";
    }
}
