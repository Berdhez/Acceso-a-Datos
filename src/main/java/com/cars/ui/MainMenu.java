package com.cars.ui;

import java.util.Scanner;

public class MainMenu {

    private final PersonMenu personMenu = new PersonMenu();
    private final CarMenu carMenu = new CarMenu();
    private final AccidentMenu accidentMenu = new AccidentMenu();
    private final PolicyMenu policyMenu = new PolicyMenu();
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
        System.out.println("\n========== CARS APP ==========");
        System.out.println("1. Personas");
        System.out.println("2. Coches");
        System.out.println("3. Accidentes");
        System.out.println("4. Pólizas");
        System.out.println("0. Salir");
        System.out.print("Opción: ");
    }

    private boolean handleOption(String option) {
        switch (option) {
            case "1" -> personMenu.show();
            case "2" -> carMenu.show();
            case "3" -> accidentMenu.show();
            case "4" -> policyMenu.show();
            case "0" -> { return false; }
            default -> System.out.println("Opción no válida.");
        }
        return true;
    }
}
