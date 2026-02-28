package com.cars.ui;

import com.cars.model.Accident;
import com.cars.service.AccidentService;
import com.cars.service.CarService;
import java.util.List;
import java.util.Scanner;

public class AccidentMenu {

    private final AccidentService accidentService = new AccidentService();
    private final CarService carService = new CarService();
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
        System.out.println("1. Añadir");
        System.out.println("2. Listar");
        System.out.println("3. Borrar");
        System.out.println("4. Filtrar por localización");
        System.out.println("0. Volver");
        System.out.print("Opción: ");
    }

    private boolean handleOption(String option) {
        switch (option) {
            case "1" -> addAccidents();
            case "2" -> listAccidents();
            case "3" -> deleteAccident();
            case "4" -> filterByLocation();
            case "0" -> {
                return false;
            }
            default -> System.out.println("Opción no válida.");
        }
        return true;
    }

    private void addAccidents() {
        while (true) {
            System.out.print("Número de atestado (0 para terminar): ");
            String id = scanner.nextLine().trim();
            if (id.equals("0"))
                return;

            System.out.print("Localización: ");
            String location = scanner.nextLine().trim();

            System.out.println("Coches disponibles:");
            carService.findAll().forEach(System.out::println);
            System.out.print("ID del coche implicado (CAR): ");
            String carId = scanner.nextLine().trim();

            boolean linked = accidentService.createAccidentForCar(new Accident(id, location), carId);
            if (!linked) {
                System.out.println("Aviso: coche no encontrado, accidente creado sin coche vinculado.");
            } else {
                System.out.println("Accidente añadido y vinculado al coche.");
            }
        }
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
        System.out.println("Localizaciones disponibles:");
        accidentService.findAll().stream()
                .map(a -> a.getLocation())
                .distinct()
                .forEach(System.out::println);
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
