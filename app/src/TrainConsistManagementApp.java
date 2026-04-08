package com.railway.app;

import java.util.HashSet;
import java.util.Set;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("===================================");
        System.out.println("UC3 - Track Unique Bogie IDs");
        System.out.println("===================================\n");

        // Create HashSet for bogie IDs
        Set<String> bogieIds = new HashSet<>();

        // ADD IDs (including duplicates)
        bogieIds.add("BG101");
        bogieIds.add("BG102");
        bogieIds.add("BG103");
        bogieIds.add("BG104");

        // Duplicate entries (will be ignored automatically)
        bogieIds.add("BG101");
        bogieIds.add("BG102");

        // Display final set
        System.out.println("Unique Bogie IDs:");
        System.out.println(bogieIds);

        System.out.println("\nUC3 operations completed successfully...");
    }
}