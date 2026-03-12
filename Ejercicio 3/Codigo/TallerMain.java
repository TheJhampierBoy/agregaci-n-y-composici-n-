public class TallerMain {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE GESTIÓN DE TALLER AUTOMOTRIZ ===\n");

        // Crear propietarios
        Propietario prop1 = new Propietario("Ana María López", "52123456", "3101234567", "Calle 45 #12-34");
        Propietario prop2 = new Propietario("Carlos Mendoza", "80987654", "3209876543", "Carrera 20 #56-78");
        
        System.out.println("Propietarios registrados:");
        System.out.println("  - " + prop1);
        System.out.println("  - " + prop2);
        System.out.println();

        // Crear vehículos (Agregación con propietario)
        Vehiculo veh1 = new Vehiculo("ABC123", "Toyota", "Corolla", 2020, prop1);
        Vehiculo veh2 = new Vehiculo("XYZ789", "Chevrolet", "Spark", 2019, prop1);
        Vehiculo veh3 = new Vehiculo("DEF456", "Mazda", "3", 2021, prop2);
        
        System.out.println("Vehículos registrados:");
        System.out.println("  - " + veh1);
        System.out.println("  - " + veh2);
        System.out.println("  - " + veh3);
        System.out.println();

        // Crear mecánicos
        Mecanico mec1 = new Mecanico("Pedro Ramírez", "1234567890", "Mecánica general", "3301234567");
        Mecanico mec2 = new Mecanico("Luis Fernández", "0987654321", "Electricidad automotriz", "3409876543");
        
        System.out.println("Mecánicos registrados:");
        System.out.println("  - " + mec1);
        System.out.println("  - " + mec2);
        System.out.println();

        // Crear orden de servicio (Agregación con vehículo y mecánico)
        OrdenServicio orden1 = new OrdenServicio("OS-001", "2026-02-19", "Ruido en el motor", veh1, mec1);
        
        System.out.println("Orden de servicio creada:");
        System.out.println(orden1);
        System.out.println();

        // Agregar trabajos a la orden (Composición)
        System.out.println("Agregando trabajos a la orden...");
        orden1.agregarTrabajo("Cambio de aceite", 80000, "Aceite sintético 5W-30");
        orden1.agregarTrabajo("Cambio de filtro de aire", 35000, "Filtro de aire original");
        orden1.agregarTrabajo("Revisión de frenos", 120000, "Pastillas de freno delanteras");
        
        System.out.println("Trabajos agregados: " + orden1.getTrabajos().size());
        System.out.println();

        // Mostrar trabajos
        System.out.println("Trabajos realizados:");
        for (Trabajo trabajo : orden1.getTrabajos()) {
            System.out.println("  - " + trabajo);
        }
        System.out.println("Costo total: $" + orden1.calcularCostoTotal());
        System.out.println();

        // Demostrar COMPOSICIÓN: eliminar orden elimina sus trabajos
        System.out.println("=== DEMOSTRACIÓN DE COMPOSICIÓN ===");
        System.out.println("Trabajos antes de eliminar orden: " + orden1.getTrabajos().size());
        
        orden1.eliminarTodosLosTrabajos();
        
        System.out.println("Trabajos después de eliminar orden: " + orden1.getTrabajos().size());
        System.out.println("(Los trabajos se eliminaron porque tienen composición con la orden)");
        System.out.println();

        // Demostrar AGREGACIÓN: el mecánico puede trabajar en diferentes talleres
        System.out.println("=== DEMOSTRACIÓN DE AGREGACIÓN ===");
        OrdenServicio orden2 = new OrdenServicio("OS-002", "2026-02-19", "Falla eléctrica", veh3, mec2);
        orden2.agregarTrabajo("Diagnóstico eléctrico", 50000, "Ninguno");
        orden2.agregarTrabajo("Cambio de batería", 280000, "Batería 12V 60Ah");
        
        System.out.println("Nueva orden de servicio:");
        System.out.println(orden2);
        System.out.println("\nTrabajos de la nueva orden:");
        for (Trabajo trabajo : orden2.getTrabajos()) {
            System.out.println("  - " + trabajo);
        }
        System.out.println("Costo total: $" + orden2.calcularCostoTotal());
        
        System.out.println("\nEl mecánico " + mec2.getNombre() + " puede trabajar en diferentes talleres");
        System.out.println("(El mecánico tiene agregación con las órdenes de servicio)");
        
        System.out.println("\n=== FIN DEL SISTEMA ===");
    }
}
