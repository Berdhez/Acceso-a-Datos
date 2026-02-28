package com.cars.ui;

import com.cars.model.Car;
import com.cars.model.Policy;
import com.cars.service.CarService;
import com.cars.service.PolicyService;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class PolicyMenu {

    private final PolicyService policyService = new PolicyService();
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
        System.out.println("\n--- Pólizas ---");
        System.out.println("1. Añadir");
        System.out.println("2. Listar");
        System.out.println("3. Borrar");
        System.out.println("0. Volver");
        System.out.print("Opción: ");
    }

    private boolean handleOption(String option) {
        switch (option) {
            case "1" -> addPolicies();
            case "2" -> listPolicies();
            case "3" -> deletePolicy();
            case "0" -> {
                return false;
            }
            default -> System.out.println("Opción no válida.");
        }
        return true;
    }

    private void addPolicies() {
        while (true) {
            System.out.print("ID de póliza (0 para terminar): ");
            String id = scanner.nextLine().trim();
            if (id.equals("0"))
                return;

            System.out.println("Coches sin póliza:");
            carService.findCarsWithoutPolicy().forEach(System.out::println);
            System.out.print("ID del coche (CAR): ");
            String carId = scanner.nextLine().trim();

            Optional<Car> car = policyService.findCarById(carId);
            if (car.isEmpty()) {
                System.out.println("Coche no encontrado.");
                continue;
            }
            try {
                policyService.createPolicy(new Policy(id, car.get()));
                System.out.println("Póliza añadida.");
            } catch (IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void listPolicies() {
        List<Policy> policies = policyService.findAll();
        if (policies.isEmpty()) {
            System.out.println("No hay pólizas.");
            return;
        }
        policies.forEach(System.out::println);
    }

    private void deletePolicy() {
        System.out.print("ID a borrar: ");
        String id = scanner.nextLine().trim();
        try {
            policyService.deletePolicy(id);
            System.out.println("Póliza borrada.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
