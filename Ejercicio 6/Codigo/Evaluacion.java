public class Evaluacion {
    private String tipo;
    private String fecha;
    private double porcentaje;

    public Evaluacion(String tipo, String fecha, double porcentaje) {
        this.tipo = tipo;
        this.fecha = fecha;
        this.porcentaje = porcentaje;
    }

    public String getTipo() { return tipo; }
    public String getFecha() { return fecha; }
    public double getPorcentaje() { return porcentaje; }

    public void setTipo(String tipo) { this.tipo = tipo; }
    public void setFecha(String fecha) { this.fecha = fecha; }
    public void setPorcentaje(double porcentaje) { 
        if (porcentaje >= 0 && porcentaje <= 100) this.porcentaje = porcentaje; 
    }

    @Override
    public String toString() {
        return "Evaluacion{tipo='" + tipo + "', fecha='" + fecha + "', porcentaje=" + porcentaje + "%}";
    }
}
