public class Capitulo {
    private String titulo;
    private int numeroCapitulo;
    private int numeroPaginas;
    private String contenidoResumen;

    public Capitulo(String titulo, int numeroCapitulo, int numeroPaginas) {
        this.titulo = titulo;
        this.numeroCapitulo = numeroCapitulo;
        this.numeroPaginas = numeroPaginas;
    }

    public String getTitulo() { return titulo; }
    public int getNumeroCapitulo() { return numeroCapitulo; }
    public int getNumeroPaginas() { return numeroPaginas; }
    public String getContenidoResumen() { return contenidoResumen; }

    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setNumeroCapitulo(int numeroCapitulo) { this.numeroCapitulo = numeroCapitulo; }
    public void setNumeroPaginas(int numeroPaginas) { 
        if (numeroPaginas > 0) this.numeroPaginas = numeroPaginas; 
    }
    public void setContenidoResumen(String contenidoResumen) { this.contenidoResumen = contenidoResumen; }

    @Override
    public String toString() {
        return "Capítulo " + numeroCapitulo + ": '" + titulo + "' (" + numeroPaginas + " páginas)";
    }
}
