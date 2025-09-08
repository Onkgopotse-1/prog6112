package com.tvseries.main;

import com.tvseries.service.SeriesService;
import java.util.Scanner;

public class MainApplication {
    private final SeriesService seriesService;
    private final Scanner scanner;

    public MainApplication() {
        seriesService = new SeriesService();
        scanner = new Scanner(System.in);
    }

    public void startApplication() {
        displayWelcomeScreen();
        
        while (true) {
            displayMainMenu();
            String choice = scanner.nextLine();
            
            switch (choice) {
                case "1" -> seriesService.captureSeries();
                case "2" -> seriesService.searchSeries();
                case "3" -> seriesService.updateSeries();
                case "4" -> seriesService.deleteSeries();
                case "5" -> seriesService.printSeriesReport();
                case "6" -> seriesService.exitApplication();
                default -> System.out.println("Invalid choice. Please try again.");
            }
            
            System.out.print("Enter (1) to launch menu or any other key to exit: ");
            String continueChoice = scanner.nextLine();
            if (!continueChoice.equals("1")) {
                seriesService.exitApplication();
            }
        }
    }

    private void displayWelcomeScreen() {
        System.out.println("LATEST SERIES - 2025");
        System.out.println("*******************************");
        System.out.print("Enter (1) to launch menu or any other key to exit: ");
        
        String choice = scanner.nextLine();
        if (!choice.equals("1")) {
            System.exit(0);
        }
    }

    private void displayMainMenu() {
        System.out.println("\nPlease select one of the following menu items:");
        System.out.println("(1) Capture a new series.");
        System.out.println("(2) Search for a series.");
        System.out.println("(3) Update series age restriction");
        System.out.println("(4) Delete a series.");
        System.out.println("(5) Print series report - 2025");
        System.out.println("(6) Exit Application.");
        System.out.print("Enter your choice: ");
    }

    public static void main(String[] args) {
        MainApplication app = new MainApplication();
        app.startApplication();
    }
}