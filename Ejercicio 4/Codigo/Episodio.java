public class Episodio {
    private String titulo;
    private int duracionMinutos;
    private int numeroEpisodio;

    public Episodio(String titulo, int duracionMinutos, int numeroEpisodio) {
        this.titulo = titulo;
        this.duracionMinutos = duracionMinutos;
        this.numeroEpisodio = numeroEpisodio;
    }

    public String getTitulo() { return titulo; }
    public int getDuracionMinutos() { return duracionMinutos; }
    public int getNumeroEpisodio() { return numeroEpisodio; }

    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setDuracionMinutos(int duracionMinutos) { 
        if (duracionMinutos > 0) this.duracionMinutos = duracionMinutos; 
    }
    public void setNumeroEpisodio(int numeroEpisodio) { 
        if (numeroEpisodio > 0) this.numeroEpisodio = numeroEpisodio; 
    }

    @Override
    public String toString() {
        return "Episodio{" + numeroEpisodio + ". '" + titulo + "', duracion=" + duracionMinutos + " min}";
    }
}
