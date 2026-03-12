public class Ingeniero {
    private String nombre;
    private String numeroIdentificacion;
    private String especialidad;
    private String telefono;

    public Ingeniero(String nombre, String numeroIdentificacion, String especialidad, String telefono) {
        this.nombre = nombre;
        this.numeroIdentificacion = numeroIdentificacion;
        this.especialidad = especialidad;
        this.telefono = telefono;
    }

    public String getNombre() { return nombre; }
    public String getNumeroIdentificacion() { return numeroIdentificacion; }
    public String getEspecialidad() { return especialidad; }
    public String getTelefono() { return telefono; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setNumeroIdentificacion(String numeroIdentificacion) { this.numeroIdentificacion = numeroIdentificacion; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    @Override
    public String toString() {
        return "Ingeniero{nombre='" + nombre + "', id='" + numeroIdentificacion + "', especialidad='" + especialidad + "'}";
    }
}
