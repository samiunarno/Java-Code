import java.util.Scanner;
import java.util.UUID;

public class DeskApp {

    // Desk class with UUID for unique desk number
    public static class Desk {
        private String color;
        private int height;
        private float weight;
        private String deskNum; // Unique desk number using UUID

        // Constructor
        public Desk(String color, int height, float weight) {
            this.color = color;
            this.height = height;
            this.weight = weight;
            this.deskNum = UUID.randomUUID().toString(); // Generate unique desk number using UUID
        }

        // Getter Methods
        public String getDeskNum() {
            return deskNum;
        }

        public String getColor() {
            return color;
        }

        public int getHeight() {
            return height;
        }

        public float getWeight() {
            return weight;
        }

        // Business logic methods
        public boolean isAdjustable() {
            return height > 70;
        }

        public String getDeskType() {
            if (weight < 10.0f) {
                return "Lightweight Desk";
            } else if (weight < 20.0f) {
                return "Standard Desk";
            } else {
                return "Heavy Duty Desk";
            }
        }

        public void displayDeskInfo() {
            System.out.println("Desk #" + deskNum);
            System.out.println("Color: " + color);
            System.out.println("Height: " + height + " cm");
            System.out.println("Weight: " + weight + " kg");
            System.out.println("Type: " + getDeskType());
            System.out.println("Adjustable: " + (isAdjustable() ? "Yes" : "No"));
            System.out.println("------------------------");
        }
    }

    // DeskManager class to track total number of desks
    public static class DeskManager {
        private int deskCounter = 0; // Instance-specific counter

        // Method to create a desk
        public Desk createDesk(String color, int height, float weight) {
            deskCounter++; // Increment the counter for each new desk created
            Desk newDesk = new Desk(color, height, weight); // Create the desk with UUID
            return newDesk;
        }

        // Method to get the total number of desks created
        public int getDeskCount() {
            return deskCounter;
        }
    }

    // Helper method to validate the color input
    public static String validateColor(String color) {
        // Valid colors list
        String[] validColors = {"Brown", "White", "Oak", "Black"};
        for (String validColor : validColors) {
            if (validColor.equalsIgnoreCase(color)) {
                return validColor;
            }
        }
        // If color is invalid, return "Unknown"
        return "Unknown";
    }

    // Helper method to validate the height input
    public static int validateHeight(int height) {
        if (height >= 60 && height <= 100) {
            return height;
        } else {
            System.out.println("Invalid height! Height should be between 60 and 100 cm. Setting to default (75 cm).");
            return 75; // Default height
        }
    }

    // Helper method to validate the weight input
    public static float validateWeight(float weight) {
        if (weight >= 5 && weight <= 50) {
            return weight;
        } else {
            System.out.println("Invalid weight! Weight should be between 5 and 50 kg. Setting to default (15.5 kg).");
            return 15.5f; // Default weight
        }
    }

    // Main method to test the Desk creation and DeskManager functionality
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Scanner for user input
        DeskManager manager = new DeskManager();   // DeskManager to handle desk creation

        System.out.println("How many desks do you want to create?");
        int numberOfDesks = scanner.nextInt();
        scanner.nextLine(); // Consume newline character

        // Loop to create desks based on user input
        for (int i = 0; i < numberOfDesks; i++) {
            System.out.println("\nEnter details for Desk #" + (i + 1) + ":");

            // Get user input for desk color, height, and weight
            System.out.print("Enter color: ");
            String color = scanner.nextLine();
            color = validateColor(color); // Validate the color input

            System.out.print("Enter height (in cm): ");
            int height = scanner.nextInt();
            height = validateHeight(height); // Validate the height input

            System.out.print("Enter weight (in kg): ");
            float weight = scanner.nextFloat();
            weight = validateWeight(weight); // Validate the weight input
            scanner.nextLine(); // Consume newline character after reading float

            // Create the desk using the manager
            Desk desk = manager.createDesk(color, height, weight);

            // Display the desk information
            desk.displayDeskInfo();
        }

        // Display total number of desks created
        System.out.println("Total desks created: " + manager.getDeskCount());
        
        scanner.close(); // Close the scanner
    }
}
