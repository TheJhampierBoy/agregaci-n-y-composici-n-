public class EventosMain {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE GESTIÓN DE EVENTOS CORPORATIVOS ===\n");

        // Crear cliente
        Cliente cliente1 = new Cliente("Empresa Tech Solutions", "900123456-7", "3101234567");
        System.out.println("Cliente registrado:");
        System.out.println(cliente1);
        System.out.println();

        // Crear evento
        Evento evento1 = new Evento("Lanzamiento de Producto", "2026-03-15", "Centro de Convenciones", cliente1);
        System.out.println("Evento creado:");
        System.out.println(evento1);
        System.out.println();

        // Crear proveedores (Agregación)
        Proveedor prov1 = new Proveedor("SonidoPro", "Sonido", "3201234567", "contacto@sonidopro.com");
        Proveedor prov2 = new Proveedor("Luces Espectaculares", "Iluminación", "3301234567", "info@lucesesp.com");
        Proveedor prov3 = new Proveedor("Catering Gourmet", "Catering", "3401234567", "ventas@cateringgourmet.com");

        System.out.println("Proveedores registrados:");
        System.out.println("  - " + prov1);
        System.out.println("  - " + prov2);
        System.out.println("  - " + prov3);
        System.out.println();

        // Agregar proveedores al evento
        evento1.agregarProveedor(prov1);
        evento1.agregarProveedor(prov2);
        evento1.agregarProveedor(prov3);
        System.out.println("Proveedores asignados al evento");
        System.out.println("Evento actualizado: " + evento1);
        System.out.println();

        // Crear actividades (Composición)
        System.out.println("Programando actividades del evento...");
        evento1.agregarActividad("09:00", 30, "María González", "Registro de asistentes");
        evento1.agregarActividad("09:30", 60, "Carlos Pérez", "Presentación corporativa");
        evento1.agregarActividad("10:30", 15, "Staff", "Coffee break");
        evento1.agregarActividad("10:45", 90, "Juan Rodríguez", "Demostración del producto");
        evento1.agregarActividad("12:15", 60, "Catering", "Almuerzo");

        System.out.println("Actividades programadas: " + evento1.getActividades().size());
        System.out.println();

        // Mostrar actividades
        System.out.println("Agenda del evento:");
        for (Actividad actividad : evento1.getActividades()) {
            System.out.println("  - " + actividad);
        }
        System.out.println();

        // Demostrar COMPOSICIÓN: eliminar evento elimina sus actividades
        System.out.println("=== DEMOSTRACIÓN DE COMPOSICIÓN ===");
        System.out.println("Actividades antes de cancelar evento: " + evento1.getActividades().size());
        
        evento1.eliminarTodasLasActividades();
        
        System.out.println("Actividades después de cancelar evento: " + evento1.getActividades().size());
        System.out.println("(Las actividades se eliminaron porque tienen composición con el evento)");
        System.out.println();

        // Demostrar AGREGACIÓN: eliminar proveedor del evento no elimina al proveedor
        System.out.println("=== DEMOSTRACIÓN DE AGREGACIÓN ===");
        System.out.println("Proveedores del evento antes: " + evento1.getProveedores().size());
        evento1.eliminarProveedor(prov1);
        System.out.println("Proveedores del evento después: " + evento1.getProveedores().size());
        System.out.println("El proveedor sigue existiendo: " + prov1);
        System.out.println("(El proveedor no se eliminó porque tiene agregación con el evento)");
        System.out.println();

        // Crear otro evento
        System.out.println("=== NUEVO EVENTO ===");
        Cliente cliente2 = new Cliente("Corporación Global", "900987654-3", "3509876543");
        Evento evento2 = new Evento("Conferencia Anual", "2026-04-20", "Hotel Grand Plaza", cliente2);
        
        // El mismo proveedor puede trabajar en varios eventos (Agregación)
        evento2.agregarProveedor(prov2);
        evento2.agregarProveedor(prov3);
        
        evento2.agregarActividad("08:00", 30, "Recepción", "Registro");
        evento2.agregarActividad("08:30", 120, "Director General", "Conferencia magistral");
        evento2.agregarActividad("10:30", 30, "Staff", "Networking");
        
        System.out.println("Nuevo evento creado:");
        System.out.println(evento2);
        System.out.println("\nActividades del nuevo evento:");
        for (Actividad actividad : evento2.getActividades()) {
            System.out.println("  - " + actividad);
        }
        
        System.out.println("\n=== FIN DEL SISTEMA ===");
    }
}
