public class Vehiculo {
    private String placa;
    private String marca;
    private String modelo;
    private int año;
    private Propietario propietario; // Agregación

    public Vehiculo(String placa, String marca, String modelo, int año, Propietario propietario) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.año = año;
        this.propietario = propietario;
    }

    // Getters
    public String getPlaca() {
        return placa;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAño() {
        return año;
    }

    public Propietario getPropietario() {
        return propietario;
    }

    // Setters
    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setAño(int año) {
        if (año > 1900) {
            this.año = año;
        }
    }

    public void setPropietario(Propietario propietario) {
        this.propietario = propietario;
    }

    @Override
    public String toString() {
        return "Vehiculo{" +
                "placa='" + placa + '\'' +
                ", marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", año=" + año +
                ", propietario=" + (propietario != null ? propietario.getNombre() : "Sin propietario") +
                '}';
    }
}
