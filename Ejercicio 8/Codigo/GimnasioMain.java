public class GimnasioMain {
    public static void main(String[] args) {
        System.out.println("=== GIMNASIO ===\n");

        // Crear entrenadores (pueden trabajar con varios clientes - Agregación)
        Entrenador ent1 = new Entrenador("Marco Pérez", "1122334455", "Musculación", "3001234567");
        Entrenador ent2 = new Entrenador("Sofia Gómez", "5566778899", "Cardio", "3209876543");

        System.out.println("Entrenadores registrados:");
        System.out.println("  - " + ent1);
        System.out.println("  - " + ent2);
        System.out.println();

        // Crear clientes
        Cliente cliente1 = new Cliente("Juan Díaz", "12345678", "3154567890", "juan@email.com");
        Cliente cliente2 = new Cliente("María López", "87654321", "3176543210", "maria@email.com");

        System.out.println("Clientes registrados:");
        System.out.println("  - " + cliente1);
        System.out.println("  - " + cliente2);
        System.out.println();

        // Asignar trainers a clientes (Agregación)
        cliente1.agregarEntrenador(ent1);
        cliente1.agregarEntrenador(ent2);
        cliente2.agregarEntrenador(ent1);

        System.out.println("=== DEMOSTRACIÓN DE AGREGACIÓN ===");
        System.out.println("Entrenadores del cliente 1:");
        for (Entrenador ent : cliente1.getEntrenadores()) {
            System.out.println("  - " + ent);
        }
        System.out.println("Un entrenador puede trabajar con varios clientes");
        System.out.println();

        // Crear plan de entrenamiento (Composición)
        PlanEntrenamiento plan1 = new PlanEntrenamiento("Fuerza Total", "2026-01-15", 3);
        
        // Crear rutinas (Composición)
        Rutina rutina1 = new Rutina("Pierna", 2);
        rutina1.agregarEjercicio(new Ejercicio("Sentadilla", 4, 12, 90, "Piernas"));
        rutina1.agregarEjercicio(new Ejercicio("Prensa", 3, 15, 60, "Piernas"));
        rutina1.agregarEjercicio(new Ejercicio("Peso Muerto", 4, 10, 120, "Piernas"));

        Rutina rutina2 = new Rutina("Pecho", 2);
        rutina2.agregarEjercicio(new Ejercicio("Press Banca", 4, 10, 90, "Pecho"));
        rutina2.agregarEjercicio(new Ejercicio("Pullover", 3, 12, 60, "Pecho"));
        rutina2.agregarEjercicio(new Ejercicio("Aperturas", 3, 15, 45, "Pecho"));

        plan1.agregarRutina(rutina1);
        plan1.agregarRutina(rutina2);

        cliente1.agregarPlan(plan1);

        System.out.println("Plan de entrenamiento creado:");
        System.out.println(plan1);
        System.out.println();

        System.out.println("Rutinas del plan:");
        for (Rutina rut : plan1.getRutinas()) {
            System.out.println("  - " + rut);
            for (Ejercicio ej : rut.getEjercicios()) {
                System.out.println("    * " + ej);
            }
        }
        System.out.println();

        // Demostrar COMPOSICIÓN: eliminar plan elimina sus rutinas
        System.out.println("=== DEMOSTRACIÓN DE COMPOSICIÓN ===");
        System.out.println("Rutinas en plan antes: " + plan1.getRutinas().size());
        
        cliente1.eliminarPlan(plan1);
        
        System.out.println("Rutinas en plan después: " + plan1.getRutinas().size());
        System.out.println("(Las rutinas se eliminaron porque tienen composición con el plan)");
        System.out.println();

        // Crear segundo cliente con su propio plan
        PlanEntrenamiento plan2 = new PlanEntrenamiento("Cardio Intensivo", "2026-02-01", 2);
        
        Rutina rutina3 = new Rutina("Cardio", 3);
        rutina3.agregarEjercicio(new Ejercicio("Cinta", 1, 30, 0, "Cardiovascular"));
        rutina3.agregarEjercicio(new Ejercicio("Bicicleta", 1, 25, 0, "Cardiovascular"));
        rutina3.agregarEjercicio(new Ejercicio("Elíptica", 1, 20, 0, "Cardiovascular"));

        plan2.agregarRutina(rutina3);
        cliente2.agregarPlan(plan2);

        System.out.println("Segundo cliente y su plan:");
        System.out.println(cliente2);
        System.out.println(plan2);
        System.out.println();

        // Demostrar que los clientes pueden tener varios planes
        PlanEntrenamiento plan3 = new PlanEntrenamiento("Mantención", "2026-04-01", 1);
        Rutina rutina4 = new Rutina("General", 2);
        rutina4.agregarEjercicio(new Ejercicio("Circuito", 3, 15, 60, "Full Body"));
        plan3.agregarRutina(rutina4);
        
        cliente2.agregarPlan(plan3);

        System.out.println("Cliente 2 tiene " + cliente2.getPlanes().size() + " planes de entrenamiento");
        System.out.println("(Un cliente puede contratar varios planes)");
        
        System.out.println("\n=== FIN DEL SISTEMA ===");
    }
}
