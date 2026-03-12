public class ViajesMain {
    public static void main(String[] args) {
        System.out.println("=== AGENCIA DE VIAJES ===\n");

        // Crear clientes
        Cliente cliente1 = new Cliente("Carlos Mendoza", "1234567890", "3001234567", "carlos@email.com");
        Cliente cliente2 = new Cliente("Ana García", "0987654321", "3109876543", "ana@email.com");

        System.out.println("Clientes registrados:");
        System.out.println("  - " + cliente1);
        System.out.println("  - " + cliente2);
        System.out.println();

        // Crear viaje (Composición con reservas y actividades)
        Viaje viaje1 = new Viaje("Cancún, México", "2026-04-15", 1500000);
        
        // Agregar reservas de hotel (Composición)
        ReservaHotel reserva1 = new ReservaHotel("Grand Oasis", "2026-04-15", "2026-04-22", 150000, 501, "Suite");
        ReservaHotel reserva2 = new ReservaHotel("Grand Oasis", "2026-04-22", "2026-04-25", 120000, 502, "Deluxe");
        
        viaje1.agregarReservaHotel(reserva1);
        viaje1.agregarReservaHotel(reserva2);

        // Agregar actividades (Composición)
        viaje1.agregarActividad(new Actividad("Tour Chichén Itzá", "09:00", 4, 50000, "Yucatán"));
        viaje1.agregarActividad(new Actividad("Cenote Sagrada", "14:00", 3, 45000, "Tulum"));
        viaje1.agregarActividad(new Actividad("Snorkel en Isla Mujeres", "10:00", 5, 80000, "Isla Mujeres"));
        viaje1.agregarActividad(new Actividad("Show de luciérnagas", "20:00", 2, 35000, "Riviera Maya"));

        // Asignar viaje al cliente (Agregación)
        cliente1.agregarViaje(viaje1);

        System.out.println("Viaje creado:");
        System.out.println(viaje1);
        System.out.println();

        System.out.println("Reservas de hotel:");
        for (ReservaHotel res : viaje1.getReservasHotel()) {
            System.out.println("  - " + res);
        }
        System.out.println();

        System.out.println("Actividades programadas:");
        for (Actividad act : viaje1.getActividades()) {
            System.out.println("  - " + act);
        }
        System.out.println();

        // Demostrar COMPOSICIÓN: eliminar viaje elimina reservas y actividades
        System.out.println("=== DEMOSTRACIÓN DE COMPOSICIÓN ===");
        System.out.println("Reservas antes: " + viaje1.getReservasHotel().size());
        System.out.println("Actividades antes: " + viaje1.getActividades().size());
        
        cliente1.eliminarViaje(viaje1);
        
        System.out.println("Reservas después: " + viaje1.getReservasHotel().size());
        System.out.println("Actividades después: " + viaje1.getActividades().size());
        System.out.println("(Las reservas y actividades se eliminaron porque tienen composición con el viaje)");
        System.out.println();

        // Demostrar AGREGACIÓN: un cliente puede reservar varios viajes
        System.out.println("=== DEMOSTRACIÓN DE AGREGACIÓN ===");
        Viaje viaje2 = new Viaje("Barcelona, España", "2026-06-01", 3500000);
        
        ReservaHotel reserva3 = new ReservaHotel("Hotel Arts", "2026-06-01", "2026-06-08", 250000, 1001, "Executive");
        viaje2.agregarReservaHotel(reserva3);
        
        viaje2.agregarActividad(new Actividad("Tour Sagrada Familia", "10:00", 3, 60000, "Barcelona"));
        viaje2.agregarActividad(new Actividad("Parque Güell", "14:00", 4, 40000, "Barcelona"));

        cliente1.agregarViaje(viaje2);

        System.out.println("Cliente 1 tiene " + cliente1.getViajes().size() + " viajes reservados");
        System.out.println("Un cliente puede reservar varios viajes (Agregación)");
        System.out.println();

        // Segundo cliente
        Viaje viaje3 = new Viaje("Cartagena, Colombia", "2026-05-10", 800000);
        
        ReservaHotel reserva4 = new ReservaHotel("Hotel Charleston", "2026-05-10", "2026-05-14", 180000, 201, "Premium");
        viaje3.agregarReservaHotel(reserva4);
        
        viaje3.agregarActividad(new Actividad("Tour histórico", "09:30", 3, 30000, "Cartagena"));
        
        cliente2.agregarViaje(viaje3);

        System.out.println("Cliente 2 reservó:");
        System.out.println("  - " + viaje3);
        
        System.out.println("\n=== FIN DEL SISTEMA ===");
    }
}
