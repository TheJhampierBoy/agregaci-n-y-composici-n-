import java.util.ArrayList;
import java.util.List;

public class Autor {
    private String nombre;
    private String biografia;
    private String pais;
    private List<Libro> libros; // Agregación

    public Autor(String nombre, String biografia, String pais) {
        this.nombre = nombre;
        this.biografia = biografia;
        this.pais = pais;
        this.libros = new ArrayList<>();
    }

    public String getNombre() { return nombre; }
    public String getBiografia() { return biografia; }
    public String getPais() { return pais; }
    public List<Libro> getLibros() { return new ArrayList<>(libros); }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setBiografia(String biografia) { this.biografia = biografia; }
    public void setPais(String pais) { this.pais = pais; }

    public void agregarLibro(Libro libro) {
        if (libro != null && !libros.contains(libro)) {
            libros.add(libro);
        }
    }

    public void eliminarLibro(Libro libro) {
        if (libros.remove(libro)) {
            libro.eliminarTodosLosCapitulos();
        }
    }

    @Override
    public String toString() {
        return "Autor{nombre='" + nombre + "', pais='" + pais + "', libros=" + libros.size() + "}";
    }
}
