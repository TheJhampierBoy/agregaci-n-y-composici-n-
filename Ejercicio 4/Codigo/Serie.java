import java.util.ArrayList;
import java.util.List;

public class Serie {
    private String titulo;
    private String genero;
    private String añoEstreno;
    private List<Temporada> temporadas; // Composición

    public Serie(String titulo, String genero, String añoEstreno) {
        this.titulo = titulo;
        this.genero = genero;
        this.añoEstreno = añoEstreno;
        this.temporadas = new ArrayList<>();
    }

    public String getTitulo() { return titulo; }
    public String getGenero() { return genero; }
    public String getAñoEstreno() { return añoEstreno; }
    public List<Temporada> getTemporadas() { return new ArrayList<>(temporadas); }

    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setGenero(String genero) { this.genero = genero; }
    public void setAñoEstreno(String añoEstreno) { this.añoEstreno = añoEstreno; }

    public void agregarTemporada(int numeroTemporada, String añoLanzamiento) {
        temporadas.add(new Temporada(numeroTemporada, añoLanzamiento));
    }

    public void agregarTemporada(Temporada temporada) {
        if (temporada != null && !temporadas.contains(temporada)) {
            temporadas.add(temporada);
        }
    }

    public void eliminarTemporada(Temporada temporada) {
        if (temporadas.remove(temporada)) {
            temporada.eliminarTodosLosEpisodios();
        }
    }

    public void eliminarTodasLasTemporadas() {
        for (Temporada temporada : temporadas) {
            temporada.eliminarTodosLosEpisodios();
        }
        temporadas.clear();
    }

    @Override
    public String toString() {
        return "Serie{titulo='" + titulo + "', genero='" + genero + "', año=" + añoEstreno + 
               ", temporadas=" + temporadas.size() + "}";
    }
}
