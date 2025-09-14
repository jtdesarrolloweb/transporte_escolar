package com.jtdesarrolloweb.transporte_escolar;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Transporte_escolar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Vehiculo> vehiculos = new ArrayList<>();

        // Crear 3 vehículos con al menos 3 personas cada uno
        System.out.println("\n--- Creación de Vehículos ---");

        // Minibus 1
        Minibus minibus1 = new Minibus("ABC-123", 10, "Escolar");
        System.out.println("\nAgregando personas al Minibus ABC-123 (Capacidad: 10)");
        minibus1.agregarPersona(new Estudiante("Ana Garcia", 8, "E001", "3ro Primaria"));
        minibus1.agregarPersona(new Estudiante("Luis Perez", 9, "E002", "4to Primaria"));
        minibus1.agregarPersona(new Profesor("Maria Lopez", 35, "P001", "Matemáticas"));
        minibus1.agregarPersona(new Estudiante("Carlos Ruiz", 7, "E003", "2do Primaria"));
        vehiculos.add(minibus1);

        // Van 1
        Van van1 = new Van("DEF-456", 7, "Blanco");
        System.out.println("\nAgregando personas a la Van DEF-456 (Capacidad: 7)");
        van1.agregarPersona(new Estudiante("Sofia Martinez", 10, "E004", "5to Primaria"));
        van1.agregarPersona(new Administrativo("Pedro Gomez", 40, "A001", "Administrador"));
        van1.agregarPersona(new Estudiante("Elena Diaz", 6, "E005", "1ro Primaria"));
        vehiculos.add(van1);

        // Bus 1
        Bus bus1 = new Bus("GHI-789", 30, "Ruta Norte");
        System.out.println("\nAgregando personas al Bus GHI-789 (Capacidad: 30)");
        bus1.agregarPersona(new Estudiante("Miguel Sanchez", 12, "E006", "6to Primaria"));
        bus1.agregarPersona(new Profesor("Laura Fernandez", 45, "P002", "Historia"));
        bus1.agregarPersona(new Administrativo("Juan Rodriguez", 50, "A002", "Contador"));
        bus1.agregarPersona(new Estudiante("Isabel Torres", 11, "E007", "6to Primaria"));
        bus1.agregarPersona(new Estudiante("Ricardo Morales", 9, "E008", "4to Primaria"));
        vehiculos.add(bus1);

        System.out.println("\n--- Información de Vehículos y Personas ---");
        for (Vehiculo v : vehiculos) {
            v.mostrarInfo();
            System.out.println("Capacidad Disponible: " + v.calcularCapacidadDisponible());
            System.out.println("----------------------------------");
        }

        scanner.close();
    }
}
