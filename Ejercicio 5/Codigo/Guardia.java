public class Guardia {
    private String nombre;
    private String numeroIdentificacion;
    private String telefono;
    private String especialidad;

    public Guardia(String nombre, String numeroIdentificacion, String telefono, String especialidad) {
        this.nombre = nombre;
        this.numeroIdentificacion = numeroIdentificacion;
        this.telefono = telefono;
        this.especialidad = especialidad;
    }

    public String getNombre() { return nombre; }
    public String getNumeroIdentificacion() { return numeroIdentificacion; }
    public String getTelefono() { return telefono; }
    public String getEspecialidad() { return especialidad; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setNumeroIdentificacion(String numeroIdentificacion) { this.numeroIdentificacion = numeroIdentificacion; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    @Override
    public String toString() {
        return "Guardia{nombre='" + nombre + "', id='" + numeroIdentificacion + "', especialidad='" + especialidad + "'}";
    }
}
