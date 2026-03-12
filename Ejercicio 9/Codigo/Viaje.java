import java.util.ArrayList;
import java.util.List;

public class Viaje {
    private String destino;
    private String fecha;
    private double costo;
    private List<ReservaHotel> reservasHotel; // Composición
    private List<Actividad> actividades; // Composición

    public Viaje(String destino, String fecha, double costo) {
        this.destino = destino;
        this.fecha = fecha;
        this.costo = costo;
        this.reservasHotel = new ArrayList<>();
        this.actividades = new ArrayList<>();
    }

    public String getDestino() { return destino; }
    public String getFecha() { return fecha; }
    public double getCosto() { return costo; }
    public List<ReservaHotel> getReservasHotel() { return new ArrayList<>(reservasHotel); }
    public List<Actividad> getActividades() { return new ArrayList<>(actividades); }

    public void setDestino(String destino) { this.destino = destino; }
    public void setFecha(String fecha) { this.fecha = fecha; }
    public void setCosto(double costo) { 
        if (costo >= 0) this.costo = costo; 
    }

    public void agregarReservaHotel(ReservaHotel reserva) {
        if (reserva != null && !reservasHotel.contains(reserva)) {
            reservasHotel.add(reserva);
        }
    }

    public void eliminarReservaHotel(ReservaHotel reserva) {
        reservasHotel.remove(reserva);
    }

    public void agregarActividad(Actividad actividad) {
        if (actividad != null && !actividades.contains(actividad)) {
            actividades.add(actividad);
        }
    }

    public void eliminarActividad(Actividad actividad) {
        actividades.remove(actividad);
    }

    public void eliminarTodasLasReservas() {
        reservasHotel.clear();
    }

    public void eliminarTodasLasActividades() {
        actividades.clear();
    }

    public void eliminarTodo() {
        eliminarTodasLasReservas();
        eliminarTodasLasActividades();
    }

    @Override
    public String toString() {
        return "Viaje{destino='" + destino + "', fecha='" + fecha + "', costo=" + costo + 
               ", reservas=" + reservasHotel.size() + ", actividades=" + actividades.size() + "}";
    }
}
