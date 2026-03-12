public class StreamingMain {
    public static void main(String[] args) {
        System.out.println("=== PLATAFORMA DE STREAMING ===\n");

        // Crear planes
        Plan planBasico = new Plan("Básico", 15000, "1 pantalla, SD");
        Plan planEstandar = new Plan("Estándar", 25000, "2 pantallas, HD");
        Plan planPremium = new Plan("Premium", 35000, "4 pantallas, 4K");

        System.out.println("Planes disponibles:");
        System.out.println("  - " + planBasico);
        System.out.println("  - " + planEstandar);
        System.out.println("  - " + planPremium);
        System.out.println();

        // Crear usuarios (Agregación con planes)
        Usuario user1 = new Usuario("María García", "maria@email.com", "pass123", planBasico);
        Usuario user2 = new Usuario("Pedro López", "pedro@email.com", "pass456", planPremium);

        System.out.println("Usuarios registrados:");
        System.out.println("  - " + user1);
        System.out.println("  - " + user2);
        System.out.println();

        // Crear serie
        Serie serie1 = new Serie("Stranger Things", "Ciencia Ficción", "2016");
        System.out.println("Serie creada: " + serie1);
        System.out.println();

        // Agregar temporadas (Composición)
        Temporada temp1 = new Temporada(1, "2016");
        temp1.agregarEpisodio("Capítulo Uno: La desaparición de Will Byers", 47, 1);
        temp1.agregarEpisodio("Capítulo Dos: La rara de Maple Street", 55, 2);
        temp1.agregarEpisodio("Capítulo Tres: Holly, Jolly", 51, 3);

        Temporada temp2 = new Temporada(2, "2017");
        temp2.agregarEpisodio("Capítulo Uno: MADMAX", 48, 1);
        temp2.agregarEpisodio("Capítulo Dos: Trick or Treat, Freak", 56, 2);

        serie1.agregarTemporada(temp1);
        serie1.agregarTemporada(temp2);

        System.out.println("Temporadas agregadas a la serie:");
        for (Temporada temp : serie1.getTemporadas()) {
            System.out.println("  - " + temp);
            System.out.println("    Episodios:");
            for (Episodio ep : temp.getEpisodios()) {
                System.out.println("      * " + ep);
            }
        }
        System.out.println();

        // Demostrar COMPOSICIÓN: eliminar temporada elimina sus episodios
        System.out.println("=== DEMOSTRACIÓN DE COMPOSICIÓN ===");
        System.out.println("Episodios en temporada 1 antes: " + temp1.getEpisodios().size());
        
        serie1.eliminarTemporada(temp1);
        
        System.out.println("Episodios en temporada 1 después: " + temp1.getEpisodios().size());
        System.out.println("(Los episodios se eliminaron porque tienen composición con la temporada)");
        System.out.println();

        // Demostrar AGREGACIÓN: el plan puede estar asociado a muchos usuarios
        System.out.println("=== DEMOSTRACIÓN DE AGREGACIÓN ===");
        Usuario user3 = new Usuario("Ana Martínez", "ana@email.com", "pass789", planPremium);
        System.out.println("Nuevo usuario con plan Premium: " + user3);
        System.out.println("El plan Premium está asociado a múltiples usuarios");
        System.out.println("(El plan tiene agregación con los usuarios)");
        
        System.out.println("\n=== FIN DEL SISTEMA ===");
    }
}
