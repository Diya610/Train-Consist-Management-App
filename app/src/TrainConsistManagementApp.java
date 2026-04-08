package com.railway.app;

public class TrainConsistManagementApp {

    // -------- CUSTOM RUNTIME EXCEPTION --------
    static class CargoSafetyException extends RuntimeException {
        public CargoSafetyException(String message) {
            super(message);
        }
    }

    // -------- GOODS BOGIE CLASS --------
    static class GoodsBogie {
        String shape;
        String cargo;

        GoodsBogie(String shape) {
            this.shape = shape;
        }

        // Assign cargo with safety validation
        void assignCargo(String cargo) {

            try {
                // Rule: Rectangular bogie cannot carry Petroleum
                if (shape.equals("Rectangular") && cargo.equals("Petroleum")) {
                    throw new CargoSafetyException("Unsafe cargo assignment: Petroleum not allowed in Rectangular bogie");
                }

                // If safe, assign cargo
                this.cargo = cargo;
                System.out.println("Cargo assigned successfully: " + cargo);

            } catch (CargoSafetyException e) {
                System.out.println("Error: " + e.getMessage());

            } finally {
                System.out.println("Cargo assignment attempt completed.\n");
            }
        }
    }

    public static void main(String[] args) {

        System.out.println("===================================");
        System.out.println("UC15 - Safe Cargo Assignment");
        System.out.println("===================================\n");

        // Create bogies
        GoodsBogie b1 = new GoodsBogie("Cylindrical");
        GoodsBogie b2 = new GoodsBogie("Rectangular");

        // SAFE assignment
        b1.assignCargo("Petroleum");

        // UNSAFE assignment
        b2.assignCargo("Petroleum");

        // Program continues
        System.out.println("Application continues running safely...");
    }
}