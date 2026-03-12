public class Sesion {
    private String fecha;
    private String procedimiento;

    public Sesion(String fecha, String procedimiento) {
        this.fecha = fecha;
        this.procedimiento = procedimiento;
    }

    // Getters
    public String getFecha() {
        return fecha;
    }

    public String getProcedimiento() {
        return procedimiento;
    }

    // Setters
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public void setProcedimiento(String procedimiento) {
        this.procedimiento = procedimiento;
    }

    @Override
    public String toString() {
        return "Sesion{" +
                "fecha='" + fecha + '\'' +
                ", procedimiento='" + procedimiento + '\'' +
                '}';
    }
}
