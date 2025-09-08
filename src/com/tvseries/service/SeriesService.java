package com.tvseries.service;

import com.tvseries.model.SeriesModel;
import java.util.ArrayList;
import java.util.Scanner;

public class SeriesService {
    private final ArrayList<SeriesModel> seriesList;
    private final Scanner scanner;

    public SeriesService() {
        seriesList = new ArrayList<>();
        scanner = new Scanner(System.in);
    }
public ArrayList<SeriesModel> getSeriesList() {
        return seriesList;
    }
    public void captureSeries() {
        System.out.println("\nCAPTURE A NEW SERIES");
        System.out.println("***********************************************");
        
        System.out.print("Enter the series id: ");
        String seriesId = scanner.nextLine();
        
        System.out.print("Enter the series name: ");
        String seriesName = scanner.nextLine();
        
        String seriesAge = getValidAgeRestriction();
        
        System.out.print("Enter the number of episodes for " + seriesName + ": ");
        String numberOfEpisodes = scanner.nextLine();
        
        SeriesModel series = new SeriesModel(seriesId, seriesName, seriesAge, numberOfEpisodes);
        seriesList.add(series);
        
        System.out.println("Series processed successfully!!!");
    }

    private String getValidAgeRestriction() {
        while (true) {
            System.out.print("Enter the series age restriction: ");
            String ageInput = scanner.nextLine();
            
            try {
                int age = Integer.parseInt(ageInput);
                if (age >= 2 && age <= 18) {
                    return ageInput;
                } else {
                    System.out.println("You have entered an incorrect series age!!!");
                    System.out.print("Please re-enter the series age >> ");
                }
            } catch (NumberFormatException e) {
                System.out.println("You have entered an incorrect series age!!!");
                System.out.print("Please re-enter the series age >> ");
            }
        }
    }

    public void searchSeries() {
        System.out.print("\nEnter the series id to search: ");
        String searchId = scanner.nextLine();
        
        boolean found = false;
        for (SeriesModel series : seriesList) {
            if (series.seriesId.equals(searchId)) {
                displaySeriesDetails(series);
                found = true;
                break;
            }
        }
        
        if (!found) {
            System.out.println("---");
            System.out.println("Series with Series Id: " + searchId + " was not found!");
            System.out.println("---");
        }
    }

    private void displaySeriesDetails(SeriesModel series) {
        System.out.println("---");
        System.out.println("SERIES ID: " + series.seriesId);
        System.out.println("SERIES NAME: " + series.seriesName);
        System.out.println("SERIES AGE RESTRICTION: " + series.seriesAge);
        System.out.println("SERIES NUMBER OF EPISODES: " + series.seriesNumberOfEpisodes);
        System.out.println("---");
    }

    public void updateSeries() {
        System.out.print("\nEnter the series id to update: ");
        String updateId = scanner.nextLine();
        
        for (SeriesModel series : seriesList) {
            if (series.seriesId.equals(updateId)) {
                System.out.print("Enter the series name: ");
                series.seriesName = scanner.nextLine();
                
                series.seriesAge = getValidAgeRestriction();
                
                System.out.print("Enter the number of episodes: ");
                series.seriesNumberOfEpisodes = scanner.nextLine();
                
                System.out.println("Series updated successfully!");
                return;
            }
        }
        
        System.out.println("Series with ID " + updateId + " not found!");
    }

    public void deleteSeries() {
        System.out.print("\nEnter the series id to delete: ");
        String deleteId = scanner.nextLine();
        
        for (int i = 0; i < seriesList.size(); i++) {
            if (seriesList.get(i).seriesId.equals(deleteId)) {
                System.out.print("Are you sure you want to delete series " + deleteId + " from the system? Yes (y) to delete: ");
                String confirmation = scanner.nextLine();
                
                if (confirmation.equalsIgnoreCase("y")) {
                    seriesList.remove(i);
                    System.out.println("Series with Series Id: " + deleteId + " was deleted!");
                } else {
                    System.out.println("Deletion cancelled.");
                }
                return;
            }
        }
        
        System.out.println("Series with ID " + deleteId + " not found!");
    }

    public void printSeriesReport() {
        System.out.println("\nSERIES REPORT - 2025");
        System.out.println("====================");
        
        if (seriesList.isEmpty()) {
            System.out.println("No series available.");
            return;
        }
        
        for (int i = 0; i < seriesList.size(); i++) {
            SeriesModel series = seriesList.get(i);
            System.out.println("Series " + (i + 1));
            System.out.println("---");
            System.out.println("SERIES ID: " + series.seriesId);
            System.out.println("SERIES NAME: " + series.seriesName);
            System.out.println("SERIES AGE RESTRICTION: " + series.seriesAge);
            System.out.println("NUMBER OF EPISODES: " + series.seriesNumberOfEpisodes);
            System.out.println("---\n");
        }
    }

    public void exitApplication() {
        System.out.println("Thank you for using TV Series Management System. Goodbye!");
        System.exit(0);
    }
} 