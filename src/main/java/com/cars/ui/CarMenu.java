package com.cars.ui;

import com.cars.model.Car;
import com.cars.model.Person;
import com.cars.service.CarService;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class CarMenu {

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
        System.out.println("\n--- Coches ---");
        System.out.println("1. Crear");
        System.out.println("2. Listar");
        System.out.println("3. Borrar");
        System.out.println("4. Coches sin póliza");
        System.out.println("5. Coches por localización de accidente y año");
        System.out.println("0. Volver");
        System.out.print("Opción: ");
    }

    private boolean handleOption(String option) {
        switch (option) {
            case "1" -> createCar();
            case "2" -> listCars();
            case "3" -> deleteCar();
            case "4" -> listCarsWithoutPolicy();
            case "5" -> listCarsByLocationAndYear();
            case "0" -> { return false; }
            default -> System.out.println("Opción no válida.");
        }
        return true;
    }

    private void createCar() {
        System.out.print("ID de matrícula: ");
        String id = scanner.nextLine().trim();
        if (id.equals("0")) return;

        System.out.print("Modelo: ");
        String model = scanner.nextLine().trim();
        System.out.print("Año: ");
        int year = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("ID del propietario: ");
        String ownerId = scanner.nextLine().trim();

        Optional<Person> owner = carService.findOwner(ownerId);
        if (owner.isEmpty()) {
            System.out.println("Propietario no encontrado.");
            return;
        }
        carService.createCar(new Car(id, model, year, owner.get()));
        System.out.println("Coche creado.");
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

    private void listCarsByLocationAndYear() {
        System.out.print("Localización del accidente: ");
        String location = scanner.nextLine().trim();
        System.out.print("Año del coche: ");
        int year = Integer.parseInt(scanner.nextLine().trim());

        List<Car> cars = carService.findCarsByAccidentLocationAndYear(location, year);
        if (cars.isEmpty()) {
            System.out.println("No se encontraron coches con esos criterios.");
            return;
        }
        cars.forEach(System.out::println);
    }
}
