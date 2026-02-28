package com.cars.ui;

import com.cars.model.Accident;
import com.cars.service.AccidentService;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class AccidentMenu {

    private final AccidentService accidentService = new AccidentService();
    private final Scanner scanner = new Scanner(System.in);

    public void show() {
        boolean running = true;
        while (running) {
            printOptions();
            String option = scanner.nextLine().trim();
            running = handleOption(option);
        }
    }

    private void printOptions() {
        System.out.println("\n--- Accidentes ---");
        System.out.println("1. Crear");
        System.out.println("2. Listar");
        System.out.println("3. Borrar");
        System.out.println("4. Filtrar por localización");
        System.out.println("0. Volver");
        System.out.print("Opción: ");
    }

    private boolean handleOption(String option) {
        switch (option) {
            case "1" -> createAccident();
            case "2" -> listAccidents();
            case "3" -> deleteAccident();
            case "4" -> filterByLocation();
            case "0" -> { return false; }
            default -> System.out.println("Opción no válida.");
        }
        return true;
    }

    private void createAccident() {
        System.out.print("Número de atestado: ");
        String id = scanner.nextLine().trim();
        if (id.equals("0")) return;

        System.out.print("Localización: ");
        String location = scanner.nextLine().trim();
        System.out.print("Fecha (YYYY-MM-DD): ");
        LocalDate date = LocalDate.parse(scanner.nextLine().trim());

        accidentService.createAccident(new Accident(id, location, date));
        System.out.println("Accidente creado.");
    }

    private void listAccidents() {
        List<Accident> accidents = accidentService.findAll();
        if (accidents.isEmpty()) {
            System.out.println("No hay accidentes.");
            return;
        }
        accidents.forEach(System.out::println);
    }

    private void deleteAccident() {
        System.out.print("Número de atestado a borrar: ");
        String id = scanner.nextLine().trim();
        try {
            accidentService.deleteAccident(id);
            System.out.println("Accidente borrado.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void filterByLocation() {
        System.out.print("Localización: ");
        String location = scanner.nextLine().trim();
        List<Accident> accidents = accidentService.findByLocation(location);
        if (accidents.isEmpty()) {
            System.out.println("No hay accidentes en esa localización.");
            return;
        }
        accidents.forEach(System.out::println);
    }
}
