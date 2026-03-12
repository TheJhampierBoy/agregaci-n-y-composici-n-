import java.util.ArrayList;
import java.util.List;

public class Odontologo {
    private String nombre;
    private String especialidad;
    private String tarjetaProfesional;
    private List<Paciente> pacientes; // Agregación: un odontólogo atiende pacientes

    public Odontologo(String nombre, String especialidad, String tarjetaProfesional) {
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.tarjetaProfesional = tarjetaProfesional;
        this.pacientes = new ArrayList<>();
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public String getTarjetaProfesional() {
        return tarjetaProfesional;
    }

    public List<Paciente> getPacientes() {
        return new ArrayList<>(pacientes); // Retorna copia para proteger encapsulación
    }

    // Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public void setTarjetaProfesional(String tarjetaProfesional) {
        this.tarjetaProfesional = tarjetaProfesional;
    }

    // Métodos de gestión de pacientes
    public void agregarPaciente(Paciente paciente) {
        if (paciente != null && !pacientes.contains(paciente)) {
            pacientes.add(paciente);
        }
    }

    public void eliminarPaciente(Paciente paciente) {
        pacientes.remove(paciente);
    }

    @Override
    public String toString() {
        return "Odontologo{" +
                "nombre='" + nombre + '\'' +
                ", especialidad='" + especialidad + '\'' +
                ", tarjetaProfesional='" + tarjetaProfesional + '\'' +
                ", cantidadPacientes=" + pacientes.size() +
                '}';
    }
}
