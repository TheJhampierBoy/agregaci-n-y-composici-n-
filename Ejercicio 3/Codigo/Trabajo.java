public class Trabajo {
    private String descripcion;
    private double costo;
    private String repuestos;

    public Trabajo(String descripcion, double costo, String repuestos) {
        this.descripcion = descripcion;
        this.costo = costo;
        this.repuestos = repuestos;
    }

    // Getters
    public String getDescripcion() {
        return descripcion;
    }

    public double getCosto() {
        return costo;
    }

    public String getRepuestos() {
        return repuestos;
    }

    // Setters
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setCosto(double costo) {
        if (costo >= 0) {
            this.costo = costo;
        }
    }

    public void setRepuestos(String repuestos) {
        this.repuestos = repuestos;
    }

    @Override
    public String toString() {
        return "Trabajo{" +
                "descripcion='" + descripcion + '\'' +
                ", costo=" + costo +
                ", repuestos='" + repuestos + '\'' +
                '}';
    }
}
