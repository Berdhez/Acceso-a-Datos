package com.cars.ui;

import com.cars.model.Person;
import com.cars.service.PersonService;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class PersonMenu {

    private final PersonService personService = new PersonService();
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
        System.out.println("\n--- Personas ---");
        System.out.println("1. Añadir");
        System.out.println("2. Listar");
        System.out.println("3. Borrar");
        System.out.println("4. Persona con más coches");
        System.out.println("0. Volver");
        System.out.print("Opción: ");
    }

    private boolean handleOption(String option) {
        switch (option) {
            case "1" -> addPersons();
            case "2" -> listPersons();
            case "3" -> deletePerson();
            case "4" -> showPersonWithMostCars();
            case "0" -> {
                return false;
            }
            default -> System.out.println("Opción no válida.");
        }
        return true;
    }

    private void addPersons() {
        while (true) {
            System.out.print("Introduzca ID (0 para terminar): ");
            String id = scanner.nextLine().trim();
            if (id.equals("0"))
                return;

            System.out.print("Nombre: ");
            String name = scanner.nextLine().trim();
            System.out.print("Dirección: ");
            String address = scanner.nextLine().trim();

            personService.createPerson(new Person(id, name, address));
            System.out.println("Persona añadida.");
        }
    }

    private void listPersons() {
        List<Person> persons = personService.findAll();
        if (persons.isEmpty()) {
            System.out.println("No hay personas.");
            return;
        }
        persons.forEach(System.out::println);
    }

    private void deletePerson() {
        List<Person> deletable = personService.findDeletablePersons();
        if (deletable.isEmpty()) {
            System.out.println("No hay personas que se puedan borrar (todas tienen coches con póliza activa).");
            return;
        }
        System.out.println("Personas que se pueden borrar:");
        deletable.forEach(System.out::println);
        System.out.print("ID a borrar: ");
        String id = scanner.nextLine().trim();
        try {
            personService.deletePerson(id);
            System.out.println("Persona borrada.");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void showPersonWithMostCars() {
        Optional<Person> person = personService.findPersonWithMostCars();
        person.ifPresentOrElse(
                p -> System.out.println("Persona con más coches: " + p),
                () -> System.out.println("No hay personas registradas."));
    }
}
