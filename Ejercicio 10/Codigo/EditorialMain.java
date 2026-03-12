public class EditorialMain {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE PUBLICACIÓN EDITORIAL ===\n");

        // Crear autores (pueden escribir varios libros - Agregación)
        Autor autor1 = new Autor("Gabriel García Márquez", "Escritor colombiano, premio Nobel de Literatura", "Colombia");
        Autor autor2 = new Autor("Mario Vargas Llosa", "Escritor peruano, premio Nobel de Literatura", "Perú");

        System.out.println("Autores registrados:");
        System.out.println("  - " + autor1);
        System.out.println("  - " + autor2);
        System.out.println();

        // Crear libro (Composición con capítulos)
        Libro libro1 = new Libro("Cien Años de Soledad", "978-3-16-148410-0", "1967-06-05");
        
        // Agregar capítulos (Composición)
        libro1.agregarCapitulo(new Capitulo("La casa de los Buendía", 1, 25));
        libro1.agregarCapitulo(new Capitulo("Melquíades y los gitanos", 2, 30));
        libro1.agregarCapitulo(new Capitulo("La guerra civil", 3, 45));
        libro1.agregarCapitulo(new Capitulo("Los diecisiete Aurelianos", 4, 50));
        libro1.agregarCapitulo(new Capitulo("El fin de Macondo", 5, 35));

        // Asignar libro al autor (Agregación)
        autor1.agregarLibro(libro1);

        System.out.println("Libro creado:");
        System.out.println(libro1);
        System.out.println();

        System.out.println("Capítulos del libro:");
        for (Capitulo cap : libro1.getCapitulos()) {
            System.out.println("  - " + cap);
        }
        System.out.println("Total páginas: " + libro1.getTotalPaginas());
        System.out.println();

        // Demostrar COMPOSICIÓN: eliminar libro elimina sus capítulos
        System.out.println("=== DEMOSTRACIÓN DE COMPOSICIÓN ===");
        System.out.println("Capítulos antes: " + libro1.getCapitulos().size());
        
        autor1.eliminarLibro(libro1);
        
        System.out.println("Capítulos después: " + libro1.getCapitulos().size());
        System.out.println("(Los capítulos se eliminaron porque tienen composición con el libro)");
        System.out.println();

        // Demostrar AGREGACIÓN: un autor puede escribir varios libros
        System.out.println("=== DEMOSTRACIÓN DE AGREGACIÓN ===");
        
        // Crear segundo libro del mismo autor
        Libro libro2 = new Libro("El Amor en los Tiempos del Cólera", "978-0-06-093456-7", "1985-01-01");
        
        libro2.agregarCapitulo(new Capitulo("Fermina Daza", 1, 40));
        libro2.agregarCapitulo(new Capitulo("Florentino Ariza", 2, 45));
        libro2.agregarCapitulo(new Capitulo("La vejez", 3, 35));
        
        autor1.agregarLibro(libro2);

        System.out.println("Autor 1 tiene " + autor1.getLibros().size() + " libros publicados");
        System.out.println("Un autor puede escribir varios libros (Agregación)");
        System.out.println();

        // Segundo autor
        System.out.println("Autor 2 (" + autor2.getNombre() + "):");
        Libro libro3 = new Libro("La Ciudad y los Perros", "978-0-06-093455-0", "1963-01-01");
        
        libro3.agregarCapitulo(new Capitulo("El Colegio", 1, 35));
        libro3.agregarCapitulo(new Capitulo("Los personajes", 2, 40));
        libro3.agregarCapitulo(new Capitulo("La investigación", 3, 30));
        
        autor2.agregarLibro(libro3);

        System.out.println("  - " + libro3);
        System.out.println("  Capítulos:");
        for (Capitulo cap : libro3.getCapitulos()) {
            System.out.println("    * " + cap);
        }
        System.out.println();

        // Demostrar que los libros tienen sus propios capítulos (independientes)
        System.out.println("Verificación de independencia:");
        System.out.println("Libro 2 capítulos: " + libro2.getCapitulos().size());
        System.out.println("Libro 3 capítulos: " + libro3.getCapitulos().size());
        System.out.println("(Cada libro gestiona sus propios capítulos de forma independiente)");
        
        System.out.println("\n=== FIN DEL SISTEMA ===");
    }
}
