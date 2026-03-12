public class SeguridadMain {
    public static void main(String[] args) {
        System.out.println("=== EMPRESA DE SEGURIDAD PRIVADA ===\n");

        // Crear empresa contratante
        EmpresaContratante empresa1 = new EmpresaContratante("Tech Solutions S.A.", "900123456-7", "Calle 100 #15-20", "3101234567");
        System.out.println("Empresa contratante registrada:");
        System.out.println(empresa1);
        System.out.println();

        // Crear guardias
        Guardia guardia1 = new Guardia("Carlos Ramírez", "1234567890", "3201234567", "Vigilancia general");
        Guardia guardia2 = new Guardia("Ana López", "0987654321", "3309876543", "Seguridad ejecutiva");
        Guardia guardia3 = new Guardia("Pedro Martínez", "1122334455", "3401122334", "Control de acceso");

        System.out.println("Guardias registrados:");
        System.out.println("  - " + guardia1);
        System.out.println("  - " + guardia2);
        System.out.println("  - " + guardia3);
        System.out.println();

        // Crear servicio de seguridad (Agregación con empresa y guardias)
        ServicioSeguridad servicio1 = new ServicioSeguridad("SS-001", "2026-02-19", 30, empresa1);
        
        servicio1.agregarGuardia(guardia1);
        servicio1.agregarGuardia(guardia2);
        servicio1.agregarGuardia(guardia3);

        System.out.println("Servicio de seguridad creado:");
        System.out.println(servicio1);
        System.out.println();

        // Agregar turnos (Composición)
        System.out.println("Programando turnos...");
        servicio1.agregarTurno("2026-02-19", "06:00", "14:00", guardia1);
        servicio1.agregarTurno("2026-02-19", "14:00", "22:00", guardia2);
        servicio1.agregarTurno("2026-02-19", "22:00", "06:00", guardia3);
        servicio1.agregarTurno("2026-02-20", "06:00", "14:00", guardia2);
        servicio1.agregarTurno("2026-02-20", "14:00", "22:00", guardia3);

        System.out.println("Turnos programados: " + servicio1.getTurnos().size());
        System.out.println();

        // Mostrar turnos
        System.out.println("Turnos del servicio:");
        for (Turno turno : servicio1.getTurnos()) {
            System.out.println("  - " + turno);
        }
        System.out.println();

        // Demostrar COMPOSICIÓN: eliminar servicio elimina sus turnos
        System.out.println("=== DEMOSTRACIÓN DE COMPOSICIÓN ===");
        System.out.println("Turnos antes de eliminar servicio: " + servicio1.getTurnos().size());
        
        servicio1.eliminarTodosLosTurnos();
        
        System.out.println("Turnos después de eliminar servicio: " + servicio1.getTurnos().size());
        System.out.println("(Los turnos se eliminaron porque tienen composición con el servicio)");
        System.out.println();

        // Demostrar AGREGACIÓN: los guardias pueden trabajar en diferentes servicios
        System.out.println("=== DEMOSTRACIÓN DE AGREGACIÓN ===");
        EmpresaContratante empresa2 = new EmpresaContratante("Global Corp", "900987654-3", "Carrera 50 #80-10", "3509876543");
        ServicioSeguridad servicio2 = new ServicioSeguridad("SS-002", "2026-03-01", 15, empresa2);
        
        // El mismo guardia puede trabajar en varios servicios
        servicio2.agregarGuardia(guardia1);
        servicio2.agregarGuardia(guardia2);
        
        servicio2.agregarTurno("2026-03-01", "08:00", "16:00", guardia1);
        servicio2.agregarTurno("2026-03-01", "16:00", "00:00", guardia2);

        System.out.println("Nuevo servicio creado:");
        System.out.println(servicio2);
        System.out.println("\nTurnos del nuevo servicio:");
        for (Turno turno : servicio2.getTurnos()) {
            System.out.println("  - " + turno);
        }
        
        System.out.println("\nLos guardias pueden trabajar en diferentes servicios");
        System.out.println("(Los guardias tienen agregación con los servicios)");
        
        System.out.println("\n=== FIN DEL SISTEMA ===");
    }
}
