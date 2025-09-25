public class Desk {
    // Attributes
    private String color;
    private int height;
    private float weight;
    private int deskNum;
    private static int totalDesks = 0; // Static counter
    
    // 1. CONSTRUCTORS
    
    // Default constructor
    public Desk() {
        this.color = "Brown";
        this.height = 75;
        this.weight = 15.5f;
        this.deskNum = ++totalDesks; // Auto-assign desk number
    }
    
    // Parameterized constructor
    public Desk(String color, int height, float weight) {
        this.color = color;
        this.height = height;
        this.weight = weight;
        this.deskNum = ++totalDesks; // Auto-assign desk number
    }
    
    // Copy constructor
    public Desk(Desk otherDesk) {
        this.color = otherDesk.color;
        this.height = otherDesk.height;
        this.weight = otherDesk.weight;
        this.deskNum = ++totalDesks; // New desk number
    }
    
    // 2. GETTER METHODS (Accessors)
    
    public String getColor() {
        return color;
    }
    
    public int getHeight() {
        return height;
    }
    
    public float getWeight() {
        return weight;
    }
    
    public int getDeskNum() {
        return deskNum;
    }
    
    public static int getTotalDesks() {
        return totalDesks;
    }
    
    // 3. SETTER METHODS (Mutators)
    
    public void setColor(String color) {
        if (color != null && !color.trim().isEmpty()) {
            this.color = color;
        }
    }
    
    public void setHeight(int height) {
        if (height > 0) {
            this.height = height;
        }
    }
    
    public void setWeight(float weight) {
        if (weight > 0) {
            this.weight = weight;
        }
    }
    
    // Desk number should not be changeable after creation
    // So no setter for deskNum
    
    // 4. BUSINESS LOGIC METHODS
    
    public boolean isAdjustable() {
        return height > 70; // Example business rule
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
    
    public void adjustHeight(int newHeight) {
        if (newHeight >= 60 && newHeight <= 90) {
            this.height = newHeight;
            System.out.println("Desk height adjusted to: " + newHeight + " cm");
        } else {
            System.out.println("Invalid height! Must be between 60-90 cm");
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
    
    // 5. STATIC METHODS
    
    public static void resetDeskCounter() {
        totalDesks = 0;
    }
    
    public static Desk createStandardDesk() {
        return new Desk("Black", 80, 18.0f);
    }
    
    // 6. OVERRIDDEN METHODS (from Object class)
    
    @Override
    public String toString() {
        return "Desk{" +
               "deskNum=" + deskNum +
               ", color='" + color + '\'' +
               ", height=" + height +
               ", weight=" + weight +
               '}';
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Desk desk = (Desk) obj;
        return height == desk.height &&
               Float.compare(desk.weight, weight) == 0 &&
               deskNum == desk.deskNum &&
               color.equals(desk.color);
    }
    
    // 7. MAIN METHOD (for testing)
    
    public static void main(String[] args) {
        // Test the Desk class
        Desk desk1 = new Desk();
        Desk desk2 = new Desk("White", 85, 12.5f);
        Desk desk3 = new Desk("Oak", 70, 22.0f);
        
        System.out.println("=== Desk Information ===");
        desk1.displayDeskInfo();
        desk2.displayDeskInfo();
        desk3.displayDeskInfo();
        
        System.out.println("Total desks created: " + Desk.getTotalDesks());
        
        // Test methods
        System.out.println("\n=== Testing Methods ===");
        desk2.adjustHeight(90);
        desk2.setColor("Gray");
        System.out.println("Desk 2 color changed to: " + desk2.getColor());
        
        // Test static method
        Desk standardDesk = Desk.createStandardDesk();
        System.out.println("\nStandard Desk:");
        standardDesk.displayDeskInfo();
        
        System.out.println("Total desks now: " + Desk.getTotalDesks());
    }
}