import java.util.ArrayList;
import java.util.List;

public class Temporada {
    private int numeroTemporada;
    private String añoLanzamiento;
    private List<Episodio> episodios; // Composición

    public Temporada(int numeroTemporada, String añoLanzamiento) {
        this.numeroTemporada = numeroTemporada;
        this.añoLanzamiento = añoLanzamiento;
        this.episodios = new ArrayList<>();
    }

    public int getNumeroTemporada() { return numeroTemporada; }
    public String getAñoLanzamiento() { return añoLanzamiento; }
    public List<Episodio> getEpisodios() { return new ArrayList<>(episodios); }

    public void setNumeroTemporada(int numeroTemporada) { 
        if (numeroTemporada > 0) this.numeroTemporada = numeroTemporada; 
    }
    public void setAñoLanzamiento(String añoLanzamiento) { this.añoLanzamiento = añoLanzamiento; }

    public void agregarEpisodio(String titulo, int duracionMinutos, int numeroEpisodio) {
        episodios.add(new Episodio(titulo, duracionMinutos, numeroEpisodio));
    }

    public void agregarEpisodio(Episodio episodio) {
        if (episodio != null && !episodios.contains(episodio)) {
            episodios.add(episodio);
        }
    }

    public void eliminarTodosLosEpisodios() {
        episodios.clear();
    }

    @Override
    public String toString() {
        return "Temporada{" + numeroTemporada + ", año=" + añoLanzamiento + 
               ", episodios=" + episodios.size() + "}";
    }
}
