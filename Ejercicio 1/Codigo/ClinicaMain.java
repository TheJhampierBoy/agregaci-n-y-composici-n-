public class ClinicaMain {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE GESTIÓN DE CLÍNICA DENTAL ===\n");

        // Crear odontólogo
        Odontologo od1 = new Odontologo("Laura Pérez", "Ortodoncia", "TP-12345");
        System.out.println("Odontólogo registrado:");
        System.out.println(od1);
        System.out.println();

        // Crear paciente
        Paciente p1 = new Paciente("Carlos Gómez", "123456789", "3001234567");
        System.out.println("Paciente registrado:");
        System.out.println(p1);
        System.out.println();

        // Establecer relación odontólogo-paciente (Agregación)
        od1.agregarPaciente(p1);
        System.out.println("Paciente asignado al odontólogo");
        System.out.println("Odontólogo actualizado: " + od1);
        System.out.println();

        // Crear tratamiento
        Tratamiento t1 = new Tratamiento("2026-02-10", "Caries profunda", 350000);
        System.out.println("Tratamiento creado:");
        System.out.println(t1);
        System.out.println();

        // Agregar sesiones al tratamiento (Composición)
        System.out.println("Agregando sesiones al tratamiento...");
        t1.agregarSesion("2026-02-10", "Limpieza dental");
        t1.agregarSesion("2026-02-15", "Aplicación de resina");
        System.out.println("Sesiones agregadas: " + t1.getSesiones().size());
        System.out.println();

        // Mostrar sesiones
        System.out.println("Sesiones del tratamiento:");
        for (Sesion sesion : t1.getSesiones()) {
            System.out.println("  - " + sesion);
        }
        System.out.println();

        // Agregar tratamiento al paciente (Agregación)
        p1.agregarTratamiento(t1);
        System.out.println("Tratamiento asignado al paciente");
        System.out.println("Paciente actualizado: " + p1);
        System.out.println();

        // Demostrar COMPOSICIÓN: eliminar tratamiento elimina sus sesiones
        System.out.println("=== DEMOSTRACIÓN DE COMPOSICIÓN ===");
        System.out.println("Sesiones antes de eliminar tratamiento: " + t1.getSesiones().size());
        
        p1.eliminarTratamiento(t1);
        
        System.out.println("Sesiones después de eliminar tratamiento: " + t1.getSesiones().size());
        System.out.println("(Las sesiones se eliminaron porque tienen composición con el tratamiento)");
        System.out.println("Paciente actualizado: " + p1);
        System.out.println();

        // Crear otro tratamiento para demostrar más funcionalidad
        System.out.println("=== NUEVO TRATAMIENTO ===");
        Tratamiento t2 = new Tratamiento("2026-02-20", "Ortodoncia correctiva", 2500000);
        t2.agregarSesion("2026-02-20", "Evaluación inicial");
        t2.agregarSesion("2026-02-27", "Instalación de brackets");
        t2.agregarSesion("2026-03-06", "Ajuste mensual");
        
        p1.agregarTratamiento(t2);
        
        System.out.println("Nuevo tratamiento agregado:");
        System.out.println(t2);
        System.out.println();
        
        System.out.println("Resumen del paciente:");
        System.out.println(p1);
        System.out.println("Tratamientos activos: " + p1.getTratamientos().size());
        
        System.out.println("\nDetalles de tratamientos:");
        for (Tratamiento tratamiento : p1.getTratamientos()) {
            System.out.println("  - " + tratamiento);
            System.out.println("    Sesiones programadas:");
            for (Sesion sesion : tratamiento.getSesiones()) {
                System.out.println("      * " + sesion);
            }
        }
        
        // Demostrar AGREGACIÓN: eliminar paciente del odontólogo no elimina al paciente
        System.out.println("\n=== DEMOSTRACIÓN DE AGREGACIÓN ===");
        System.out.println("Pacientes del odontólogo antes: " + od1.getPacientes().size());
        od1.eliminarPaciente(p1);
        System.out.println("Pacientes del odontólogo después: " + od1.getPacientes().size());
        System.out.println("El paciente sigue existiendo: " + p1);
        System.out.println("(El paciente no se eliminó porque tiene agregación con el odontólogo)");
        
        System.out.println("\n=== FIN DEL SISTEMA ===");
    }
}
