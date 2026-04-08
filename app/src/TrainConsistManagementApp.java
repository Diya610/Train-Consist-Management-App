package com.railway.app;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("===================================");
        System.out.println("UC20 - Exception Handling During Search");
        System.out.println("===================================\n");

        // Create bogie array (EMPTY scenario)
        String[] bogieIds = {};

        // Search key
        String searchId = "BG101";

        // -------- FAIL-FAST VALIDATION --------
        if (bogieIds.length == 0) {
            throw new IllegalStateException("No bogies available in train. Cannot perform search.");
        }

        // -------- SEARCH LOGIC (runs only if data exists) --------
        boolean found = false;

        for (String id : bogieIds) {
            if (id.equals(searchId)) {
                found = true;
                break;
            }
        }

        // Display result
        if (found) {
            System.out.println("Bogie ID found.");
        } else {
            System.out.println("Bogie ID NOT found.");
        }

        System.out.println("\nUC20 execution completed...");
    }
}