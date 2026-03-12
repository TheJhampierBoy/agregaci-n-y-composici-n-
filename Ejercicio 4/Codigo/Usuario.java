public class Usuario {
    private String nombre;
    private String email;
    private String contraseña;
    private Plan planActivo; // Agregación

    public Usuario(String nombre, String email, String contraseña, Plan planActivo) {
        this.nombre = nombre;
        this.email = email;
        this.contraseña = contraseña;
        this.planActivo = planActivo;
    }

    public String getNombre() { return nombre; }
    public String getEmail() { return email; }
    public String getContraseña() { return contraseña; }
    public Plan getPlanActivo() { return planActivo; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setEmail(String email) { this.email = email; }
    public void setContraseña(String contraseña) { this.contraseña = contraseña; }
    public void setPlanActivo(Plan planActivo) { this.planActivo = planActivo; }

    @Override
    public String toString() {
        return "Usuario{nombre='" + nombre + "', email='" + email + "', plan=" + 
               (planActivo != null ? planActivo.getNombre() : "Sin plan") + "}";
    }
}
