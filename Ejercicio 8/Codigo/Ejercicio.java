public class Ejercicio {
    private String nombre;
    private int series;
    private int repeticiones;
    private int descansoSegundos;
    private String grupoMuscular;

    public Ejercicio(String nombre, int series, int repeticiones, int descansoSegundos, String grupoMuscular) {
        this.nombre = nombre;
        this.series = series;
        this.repeticiones = repeticiones;
        this.descansoSegundos = descansoSegundos;
        this.grupoMuscular = grupoMuscular;
    }

    public String getNombre() { return nombre; }
    public int getSeries() { return series; }
    public int getRepeticiones() { return repeticiones; }
    public int getDescansoSegundos() { return descansoSegundos; }
    public String getGrupoMuscular() { return grupoMuscular; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setSeries(int series) { 
        if (series > 0) this.series = series; 
    }
    public void setRepeticiones(int repeticiones) { 
        if (repeticiones > 0) this.repeticiones = repeticiones; 
    }
    public void setDescansoSegundos(int descansoSegundos) { 
        if (descansoSegundos >= 0) this.descansoSegundos = descansoSegundos; 
    }
    public void setGrupoMuscular(String grupoMuscular) { this.grupoMuscular = grupoMuscular; }

    @Override
    public String toString() {
        return "Ejercicio{nombre='" + nombre + "', series=" + series + ", repeticiones=" + repeticiones + 
               ", descanso=" + descansoSegundos + "s, grupoMuscular='" + grupoMuscular + "'}";
    }
}
