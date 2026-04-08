package com.railway.app;

import java.util.LinkedHashSet;
import java.util.Set;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("===================================");
        System.out.println("UC5 - Preserve Insertion Order of Bogies");
        System.out.println("===================================\n");

        // Create LinkedHashSet
        Set<String> trainFormation = new LinkedHashSet<>();

        // ADD bogies
        trainFormation.add("Engine");
        trainFormation.add("Sleeper");
        trainFormation.add("Cargo");
        trainFormation.add("Guard");

        // Try adding duplicate
        trainFormation.add("Sleeper"); // will be ignored

        // Display final formation
        System.out.println("Final Train Formation:");
        System.out.println(trainFormation);

        System.out.println("\nUC5 operations completed successfully...");
    }
}