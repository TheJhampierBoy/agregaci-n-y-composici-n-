public class Estudiante {
    private String nombre;
    private String numeroIdentificacion;
    private String grado;
    private String telefono;

    public Estudiante(String nombre, String numeroIdentificacion, String grado, String telefono) {
        this.nombre = nombre;
        this.numeroIdentificacion = numeroIdentificacion;
        this.grado = grado;
        this.telefono = telefono;
    }

    public String getNombre() { return nombre; }
    public String getNumeroIdentificacion() { return numeroIdentificacion; }
    public String getGrado() { return grado; }
    public String getTelefono() { return telefono; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setNumeroIdentificacion(String numeroIdentificacion) { this.numeroIdentificacion = numeroIdentificacion; }
    public void setGrado(String grado) { this.grado = grado; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    @Override
    public String toString() {
        return "Estudiante{nombre='" + nombre + "', id='" + numeroIdentificacion + "', grado='" + grado + "'}";
    }
}
