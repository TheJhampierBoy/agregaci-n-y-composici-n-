public class ConstruccionMain {
    public static void main(String[] args) {
        System.out.println("=== EMPRESA DE CONSTRUCCIÓN ===\n");

        // Crear ingenieros
        Ingeniero ing1 = new Ingeniero("Carlos Ramírez", "1234567890", "Estructuras", "3101234567");
        Ingeniero ing2 = new Ingeniero("Ana López", "0987654321", "Arquitectura", "3209876543");

        System.out.println("Ingenieros registrados:");
        System.out.println("  - " + ing1);
        System.out.println("  - " + ing2);
        System.out.println();

        // Crear proyecto (Agregación con ingenieros)
        ProyectoObra proyecto1 = new ProyectoObra("Edificio Residencial Torre Norte", "Calle 100 #15-20", 5000000000.0);
        proyecto1.agregarIngeniero(ing1);
        proyecto1.agregarIngeniero(ing2);

        System.out.println("Proyecto creado:");
        System.out.println(proyecto1);
        System.out.println();

        // Crear etapas (Composición)
        Etapa etapa1 = new Etapa("Cimentación", "2026-03-01", "2026-04-30");
        etapa1.agregarActividad("Excavación", 15, "Cuadrilla A");
        etapa1.agregarActividad("Pilotaje", 20, "Cuadrilla B");
        etapa1.agregarActividad("Zapatas", 25, "Cuadrilla C");

        Etapa etapa2 = new Etapa("Estructura", "2026-05-01", "2026-09-30");
        etapa2.agregarActividad("Columnas", 60, "Cuadrilla D");
        etapa2.agregarActividad("Vigas", 50, "Cuadrilla E");
        etapa2.agregarActividad("Losas", 40, "Cuadrilla F");

        Etapa etapa3 = new Etapa("Acabados", "2026-10-01", "2026-12-31");
        etapa3.agregarActividad("Mampostería", 30, "Cuadrilla G");
        etapa3.agregarActividad("Pintura", 20, "Cuadrilla H");
        etapa3.agregarActividad("Pisos", 40, "Cuadrilla I");

        proyecto1.agregarEtapa(etapa1);
        proyecto1.agregarEtapa(etapa2);
        proyecto1.agregarEtapa(etapa3);

        System.out.println("Etapas agregadas al proyecto:");
        for (Etapa etapa : proyecto1.getEtapas()) {
            System.out.println("  - " + etapa);
            System.out.println("    Actividades:");
            for (Actividad act : etapa.getActividades()) {
                System.out.println("      * " + act);
            }
        }
        System.out.println();

        // Demostrar COMPOSICIÓN: eliminar etapa elimina sus actividades
        System.out.println("=== DEMOSTRACIÓN DE COMPOSICIÓN ===");
        System.out.println("Actividades en etapa 1 antes: " + etapa1.getActividades().size());
        
        proyecto1.eliminarEtapa(etapa1);
        
        System.out.println("Actividades en etapa 1 después: " + etapa1.getActividades().size());
        System.out.println("(Las actividades se eliminaron porque tienen composición con la etapa)");
        System.out.println();

        // Demostrar AGREGACIÓN: los ingenieros pueden participar en diferentes proyectos
        System.out.println("=== DEMOSTRACIÓN DE AGREGACIÓN ===");
        ProyectoObra proyecto2 = new ProyectoObra("Centro Comercial Plaza Sur", "Carrera 50 #80-10", 8000000000.0);
        proyecto2.agregarIngeniero(ing1);
        proyecto2.agregarIngeniero(ing2);
        
        Etapa etapa4 = new Etapa("Cimentación", "2026-04-01", "2026-06-30");
        etapa4.agregarActividad("Excavación masiva", 30, "Cuadrilla J");
        etapa4.agregarActividad("Cimentación profunda", 50, "Cuadrilla K");
        
        proyecto2.agregarEtapa(etapa4);

        System.out.println("Nuevo proyecto creado:");
        System.out.println(proyecto2);
        System.out.println("\nLos ingenieros pueden participar en diferentes proyectos");
        System.out.println("(Los ingenieros tienen agregación con los proyectos)");
        
        System.out.println("\n=== FIN DEL SISTEMA ===");
    }
}
