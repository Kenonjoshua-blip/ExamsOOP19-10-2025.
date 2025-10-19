package SpekeApartmentsManager;

import java.util.Scanner;
// ... rest of the code for SpekeApartmentsManager class
public class SpekeApartmentsManager {
    
    // --- Inner Class: AccommodationArea (Modeled as specified) ---
    class AccommodationArea {
        private String areaName;
        private int occupants;
        private boolean[] lights; // 3 lights (1, 2, 3)
        
        public AccommodationArea(String name) {
            this.areaName = name;
            this.occupants = 0;
            this.lights = new boolean[3]; // default all false (OFF)
        }
        
        public String getAreaName() { return areaName; }
        
        // W - Add n occupants (Q29)
        public void addOccupants(int n) {
            if (n > 0) {
                occupants += n;
                System.out.println(n + " occupants added to " + areaName + ". Total: " + occupants);
            } else {
                 System.out.println("Warning: Cannot add a non-positive number of occupants.");
            }
        }
        
        // X - Remove n occupants (Q30) - count must not go below zero
        public void removeOccupants(int n) {
            if (n > 0) {
                int removed = Math.min(n, occupants);
                occupants -= removed;
                System.out.println(removed + " occupants removed from " + areaName + ". Total: " + occupants);
                if (removed < n) {
                    System.out.println("Note: Count cannot go below zero. Only " + removed + " were removed.");
                }
            } else {
                 System.out.println("Warning: Cannot remove a non-positive number of occupants.");
            }
        }
        
        // Y/Z - Switch light ON/OFF (Q31, Q32)
        public void switchLight(int lightNum, boolean turnOn) {
            // Validation (1-3) is done in the main method
            lights[lightNum - 1] = turnOn;
            String status = turnOn ? "ON" : "OFF";
            System.out.println("Light " + lightNum + " in " + areaName + " switched " + status);
        }
        
        // R - Report status (Q33)
        public void reportStatus() {
            System.out.println("\n=== " + areaName + " Status Report ===");
            System.out.println("Area Name: " + areaName);
            System.out.println("Current Occupants: " + occupants);
            
            StringBuilder lightStatus = new StringBuilder("Light States: ");
            for (int i = 0; i < lights.length; i++) {
                lightStatus.append("Light ").append(i + 1).append(" (").append(lights[i] ? "ON" : "OFF").append(")");
                if (i < lights.length - 1) {
                    lightStatus.append(", ");
                }
            }
            System.out.println(lightStatus.toString());
            System.out.println("=========================================\n");
        }
    }
    
    // --- Main Application Logic ---
    
    private static Scanner input = new Scanner(System.in);
    private AccommodationArea gymArea = new AccommodationArea("Gym Area"); // (Q25)
    private AccommodationArea swimmingArea = new AccommodationArea("Swimming Area"); // (Q25)
    private AccommodationArea activeArea = null;

    // Helper method for robust integer input and re-prompting (Q36)
    private int promptForInteger(String prompt) {
        int n = -1;
        while (true) {
            System.out.print(prompt);
            try {
                // Reads the entire line to prevent Scanner buffer issues in NetBeans
                String line = input.nextLine().trim(); 
                
                if (line.isEmpty()) {
                    System.out.println("Error: Input cannot be empty. Please re-enter.");
                    continue;
                }
                
                n = Integer.parseInt(line);
                
                if (n < 0) {
                    System.out.println("Error: Input must be a non-negative integer. Please re-enter.");
                    continue;
                }
                return n;
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid input. Please enter an integer only. Please re-enter.");
            }
        }
    }
    
    // Helper method to ensure an area is selected
    private boolean checkActiveArea() {
        if (activeArea == null) {
            System.out.println("Error: No active area selected! Please use 'S' to select an area first.");
            return false;
        }
        return true;
    }
    
    // Instance method containing the core loop
    public void runManager() {
        // Initialize active area
        activeArea = gymArea; 
        System.out.println("Speke Apartments Manager started. Default active area: " + activeArea.getAreaName());
        
        char choice;
        
        // Menu loop runs until Q is entered (Q38)
        do {
            // Display menu
            System.out.println("\n=== ACCOMMODATION MANAGER MENU ===");
            System.out.println("Active Area: " + (activeArea == null ? "NONE" : activeArea.getAreaName()));
            System.out.println("S - Select active area (G = Gym, P = Swimming)");
            System.out.println("W - Add n occupants");
            System.out.println("X - Remove n occupants");
            System.out.println("Y - Switch Light ON (1-3)");
            System.out.println("Z - Switch Light OFF (1-3)");
            System.out.println("R - Report Status");
            System.out.println("Q - Quit the program");
            System.out.print("Enter command: ");
            
            String commandLine = input.nextLine().trim().toUpperCase();
            
            if (commandLine.isEmpty()) {
                choice = ' ';
            } else {
                choice = commandLine.charAt(0);
            }
            
            switch (choice) {
                case 'S': // Select active area (Q28)
                    System.out.print("Select area (G for Gym, P for Swimming): ");
                    String areaInput = input.nextLine().trim().toUpperCase();
                    if (areaInput.equals("G")) {
                        activeArea = gymArea;
                        System.out.println("Active area set to: " + activeArea.getAreaName());
                    } else if (areaInput.equals("P")) {
                        activeArea = swimmingArea;
                        System.out.println("Active area set to: " + activeArea.getAreaName());
                    } else {
                        System.out.println("Error: Invalid area selection! Use G or P only.");
                    }
                    break;
                    
                case 'W': // Add occupants (Q29)
                    if (checkActiveArea()) {
                        int n = promptForInteger("Enter integer n (occupants to add): ");
                        activeArea.addOccupants(n);
                    }
                    break;
                    
                case 'X': // Remove occupants (Q30)
                    if (checkActiveArea()) {
                        int n = promptForInteger("Enter integer n (occupants to remove): ");
                        activeArea.removeOccupants(n);
                    }
                    break;
                    
                case 'Y': // Switch light ON (Q31)
                    if (checkActiveArea()) {
                        int lightNum;
                        // Light number validation loop (Q36)
                        while(true) {
                            lightNum = promptForInteger("Enter light number (1–3) to switch ON: ");
                            if (lightNum >= 1 && lightNum <= 3) {
                                activeArea.switchLight(lightNum, true);
                                break;
                            } else {
                                System.out.println("Error: Invalid light number! Must be 1, 2, or 3. Please re-enter.");
                            }
                        }
                    }
                    break;
                    
                case 'Z': // Switch light OFF (Q32)
                    if (checkActiveArea()) {
                        int lightNum;
                        // Light number validation loop (Q36)
                        while(true) {
                            lightNum = promptForInteger("Enter light number (1–3) to switch OFF: ");
                            if (lightNum >= 1 && lightNum <= 3) {
                                activeArea.switchLight(lightNum, false);
                                break;
                            } else {
                                System.out.println("Error: Invalid light number! Must be 1, 2, or 3. Please re-enter.");
                            }
                        }
                    }
                    break;
                    
                case 'R': // Report status (Q33)
                    if (checkActiveArea()) {
                        activeArea.reportStatus();
                    }
                    break;
                    
                case 'Q': // Quit program (Q34)
                    System.out.println("\nProgram terminated successfully. Goodbye!");
                    break;
                    
                default:
                    System.out.println("Invalid command. Please enter a command (S, W, X, Y, Z, R, Q).");
            }
            
        } while (choice != 'Q');
        
        input.close();
    }
    
    // Main method to start the application
    public static void main(String[] args) {
        new SpekeApartmentsManager().runManager();
    }
}