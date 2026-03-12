public class EmpresaContratante {
    private String nombre;
    private String nit;
    private String direccion;
    private String telefono;

    public EmpresaContratante(String nombre, String nit, String direccion, String telefono) {
        this.nombre = nombre;
        this.nit = nit;
        this.direccion = direccion;
        this.telefono = telefono;
    }

    public String getNombre() { return nombre; }
    public String getNit() { return nit; }
    public String getDireccion() { return direccion; }
    public String getTelefono() { return telefono; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setNit(String nit) { this.nit = nit; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    @Override
    public String toString() {
        return "EmpresaContratante{nombre='" + nombre + "', nit='" + nit + "', telefono='" + telefono + "'}";
    }
}
