package com.cars.ui;

import com.cars.model.Car;
import com.cars.model.Person;
import com.cars.service.AccidentService;
import com.cars.service.CarService;
import com.cars.service.PersonService;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class CarMenu {

    private final CarService carService = new CarService();
    private final PersonService personService = new PersonService();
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
        System.out.println("\n--- Coches ---");
        System.out.println("1. Añadir");
        System.out.println("2. Listar");
        System.out.println("3. Borrar");
        System.out.println("4. Coches sin póliza");
        System.out.println("5. Coches por localización de accidente");
        System.out.println("6. Accidentes y coches por año de coche");
        System.out.println("0. Volver");
        System.out.print("Opción: ");
    }

    private boolean handleOption(String option) {
        switch (option) {
            case "1" -> addCars();
            case "2" -> listCars();
            case "3" -> deleteCar();
            case "4" -> listCarsWithoutPolicy();
            case "5" -> listCarsByAccidentLocation();
            case "6" -> listAccidentsAndCarsByYear();
            case "0" -> {
                return false;
            }
            default -> System.out.println("Opción no válida.");
        }
        return true;
    }

    private void addCars() {
        while (true) {
            System.out.print("Introduzca ID del coche (o pulse 0 para terminar): ");
            String id = scanner.nextLine().trim();
            if (id.equals("0"))
                return;

            System.out.print("Modelo: ");
            String model = scanner.nextLine().trim();
            int year = readInt("Año: ");

            System.out.println("Introduce el ID de su propietario: ");
            System.out.println("Personas disponibles:");
            personService.findAll().forEach(System.out::println);
            String ownerId = scanner.nextLine().trim();

            Optional<Person> owner = carService.findOwner(ownerId);
            if (owner.isEmpty()) {
                System.out.println("Propietario no encontrado.");
                continue;
            }
            carService.createCar(new Car(id, model, year, owner.get()));
            System.out.println("Coche añadido.");
        }
    }

    private void listCars() {
        List<Car> cars = carService.findAll();
        if (cars.isEmpty()) {
            System.out.println("No hay coches.");
            return;
        }
        cars.forEach(System.out::println);
    }

    private void deleteCar() {
        System.out.print("ID a borrar: ");
        String id = scanner.nextLine().trim();
        try {
            carService.deleteCar(id);
            System.out.println("Coche borrado.");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void listCarsWithoutPolicy() {
        List<Car> cars = carService.findCarsWithoutPolicy();
        if (cars.isEmpty()) {
            System.out.println("Todos los coches tienen póliza.");
            return;
        }
        System.out.println("Coches sin póliza:");
        cars.forEach(System.out::println);
    }

    private void listCarsByAccidentLocation() {
        System.out.println("Localizaciones disponibles:");
        accidentService.findAll().stream()
                .map(a -> a.getLocation())
                .distinct()
                .forEach(System.out::println);
        System.out.print("Localización del accidente: ");
        String location = scanner.nextLine().trim();
        List<Car> cars = carService.findCarsByAccidentLocation(location);
        if (cars.isEmpty()) {
            System.out.println("No hay coches con accidente en esa localización.");
            return;
        }
        cars.forEach(System.out::println);
    }

    private void listAccidentsAndCarsByYear() {
        System.out.println("Años disponibles:");
        carService.findAll().stream()
                .map(c -> c.getYear())
                .distinct()
                .sorted()
                .forEach(System.out::println);
        int year = readInt("Año del coche: ");
        List<Car> cars = carService.findCarsByYear(year);
        if (cars.isEmpty()) {
            System.out.println("No hay coches de ese año con accidentes.");
            return;
        }
        cars.forEach(car -> {
            System.out.println(car);
            car.getAccidents()
                    .stream()
                    .sorted((a, b) -> a.getLocation().compareTo(b.getLocation()))
                    .forEach(acc -> System.out.println("  -> " + acc));
        });
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Introduce un número entero.");
            }
        }
    }
}
