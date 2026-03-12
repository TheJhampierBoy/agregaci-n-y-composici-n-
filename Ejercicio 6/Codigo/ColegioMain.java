public class ColegioMain {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE GESTIÓN DE COLEGIO ===\n");

        // Crear docentes
        Docente doc1 = new Docente("María González", "52123456", "Matemáticas", "3101234567");
        Docente doc2 = new Docente("Carlos Pérez", "80987654", "Ciencias", "3209876543");

        System.out.println("Docentes registrados:");
        System.out.println("  - " + doc1);
        System.out.println("  - " + doc2);
        System.out.println();

        // Crear estudiantes
        Estudiante est1 = new Estudiante("Juan López", "1001", "10°", "3301234567");
        Estudiante est2 = new Estudiante("Ana Martínez", "1002", "10°", "3409876543");
        Estudiante est3 = new Estudiante("Pedro Rodríguez", "1003", "10°", "3501122334");

        System.out.println("Estudiantes registrados:");
        System.out.println("  - " + est1);
        System.out.println("  - " + est2);
        System.out.println("  - " + est3);
        System.out.println();

        // Crear curso (Agregación con docente)
        Curso curso1 = new Curso("Matemáticas Avanzadas", "MAT-101", doc1);
        
        // Agregar estudiantes al curso (Agregación)
        curso1.agregarEstudiante(est1);
        curso1.agregarEstudiante(est2);
        curso1.agregarEstudiante(est3);

        System.out.println("Curso creado:");
        System.out.println(curso1);
        System.out.println();

        // Agregar evaluaciones (Composición)
        System.out.println("Programando evaluaciones...");
        curso1.agregarEvaluacion("Parcial 1", "2026-03-15", 30);
        curso1.agregarEvaluacion("Trabajo en clase", "2026-04-10", 20);
        curso1.agregarEvaluacion("Parcial 2", "2026-05-20", 30);
        curso1.agregarEvaluacion("Examen Final", "2026-06-25", 20);

        System.out.println("Evaluaciones programadas: " + curso1.getEvaluaciones().size());
        System.out.println();

        // Mostrar evaluaciones
        System.out.println("Evaluaciones del curso:");
        for (Evaluacion eval : curso1.getEvaluaciones()) {
            System.out.println("  - " + eval);
        }
        System.out.println();

        // Demostrar COMPOSICIÓN: eliminar curso elimina sus evaluaciones
        System.out.println("=== DEMOSTRACIÓN DE COMPOSICIÓN ===");
        System.out.println("Evaluaciones antes de eliminar curso: " + curso1.getEvaluaciones().size());
        
        curso1.eliminarTodasLasEvaluaciones();
        
        System.out.println("Evaluaciones después de eliminar curso: " + curso1.getEvaluaciones().size());
        System.out.println("(Las evaluaciones se eliminaron porque tienen composición con el curso)");
        System.out.println();

        // Demostrar AGREGACIÓN: el docente puede dictar varios cursos
        System.out.println("=== DEMOSTRACIÓN DE AGREGACIÓN ===");
        Curso curso2 = new Curso("Cálculo Diferencial", "MAT-201", doc1);
        curso2.agregarEstudiante(est1);
        curso2.agregarEstudiante(est2);
        
        curso2.agregarEvaluacion("Quiz 1", "2026-03-20", 15);
        curso2.agregarEvaluacion("Parcial", "2026-04-25", 35);
        curso2.agregarEvaluacion("Final", "2026-06-30", 50);

        System.out.println("Nuevo curso creado:");
        System.out.println(curso2);
        System.out.println("\nEvaluaciones del nuevo curso:");
        for (Evaluacion eval : curso2.getEvaluaciones()) {
            System.out.println("  - " + eval);
        }
        
        System.out.println("\nEl docente " + doc1.getNombre() + " puede dictar varios cursos");
        System.out.println("Los estudiantes pueden estar matriculados en varios cursos");
        System.out.println("(Docentes y estudiantes tienen agregación con los cursos)");
        
        System.out.println("\n=== FIN DEL SISTEMA ===");
    }
}
