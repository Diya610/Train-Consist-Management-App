package com.railway.app;

import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("===================================");
        System.out.println("UC11 - Validate Train ID & Cargo Code");
        System.out.println("===================================\n");

        // Sample inputs (you can change for testing)
        String trainId = "TRN-1234";
        String cargoCode = "PET-AB";

        // Define regex patterns
        String trainPattern = "TRN-\\d{4}";
        String cargoPattern = "PET-[A-Z]{2}";

        // Compile patterns
        Pattern trainRegex = Pattern.compile(trainPattern);
        Pattern cargoRegex = Pattern.compile(cargoPattern);

        // Create matchers
        Matcher trainMatcher = trainRegex.matcher(trainId);
        Matcher cargoMatcher = cargoRegex.matcher(cargoCode);

        // Validate inputs
        boolean isTrainValid = trainMatcher.matches();
        boolean isCargoValid = cargoMatcher.matches();

        // Display results
        System.out.println("Train ID: " + trainId);
        System.out.println("Valid Train ID? " + isTrainValid);

        System.out.println("\nCargo Code: " + cargoCode);
        System.out.println("Valid Cargo Code? " + isCargoValid);

        System.out.println("\nUC11 validation completed...");
    }
}