package com.railway.app;

import java.util.ArrayList;
import java.util.List;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        // Welcome Message
        System.out.println("=== Train Consist Management App ===");

        // Initialize Train Consist (Empty List)
        List<String> trainConsist = new ArrayList<>();

        // Display Initial Bogie Count
        System.out.println("Train initialized successfully.");
        System.out.println("Current number of bogies: " + trainConsist.size());

        // Program continues
        System.out.println("System ready for further operations.");
    }
}