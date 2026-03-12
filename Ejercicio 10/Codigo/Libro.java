import java.util.ArrayList;
import java.util.List;

public class Libro {
    private String titulo;
    private String isbn;
    private String fechaPublicacion;
    private List<Capitulo> capitulos; // Composición

    public Libro(String titulo, String isbn, String fechaPublicacion) {
        this.titulo = titulo;
        this.isbn = isbn;
        this.fechaPublicacion = fechaPublicacion;
        this.capitulos = new ArrayList<>();
    }

    public String getTitulo() { return titulo; }
    public String getIsbn() { return isbn; }
    public String getFechaPublicacion() { return fechaPublicacion; }
    public List<Capitulo> getCapitulos() { return new ArrayList<>(capitulos); }

    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public void setFechaPublicacion(String fechaPublicacion) { this.fechaPublicacion = fechaPublicacion; }

    public void agregarCapitulo(Capitulo capitulo) {
        if (capitulo != null && !capitulos.contains(capitulo)) {
            capitulos.add(capitulo);
        }
    }

    public void eliminarCapitulo(Capitulo capitulo) {
        capitulos.remove(capitulo);
    }

    public void eliminarTodosLosCapitulos() {
        capitulos.clear();
    }

    public int getTotalPaginas() {
        int total = 0;
        for (Capitulo cap : capitulos) {
            total += cap.getNumeroPaginas();
        }
        return total;
    }

    @Override
    public String toString() {
        return "Libro{titulo='" + titulo + "', isbn='" + isbn + "', publicacion='" + fechaPublicacion + 
               "', capitulos=" + capitulos.size() + "}";
    }
}
