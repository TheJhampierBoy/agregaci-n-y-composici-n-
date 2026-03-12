public class Plan {
    private String nombre;
    private double precioMensual;
    private String beneficios;

    public Plan(String nombre, double precioMensual, String beneficios) {
        this.nombre = nombre;
        this.precioMensual = precioMensual;
        this.beneficios = beneficios;
    }

    public String getNombre() { return nombre; }
    public double getPrecioMensual() { return precioMensual; }
    public String getBeneficios() { return beneficios; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setPrecioMensual(double precioMensual) { 
        if (precioMensual >= 0) this.precioMensual = precioMensual; 
    }
    public void setBeneficios(String beneficios) { this.beneficios = beneficios; }

    @Override
    public String toString() {
        return "Plan{nombre='" + nombre + "', precioMensual=" + precioMensual + ", beneficios='" + beneficios + "'}";
    }
}
