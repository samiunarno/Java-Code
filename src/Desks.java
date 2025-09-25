public class Desks {
    private String color;
    private float height;
    private float weight;
    private int deskNum;

    public Desks() {
        height = 0.0f;
        weight = 10.0f;
        deskNum = 1;
        color = "Red";
    }

    // Fixed setHeight method - actually set the height value
    public void setHeight(float height) {
        if(height >= 1.5f) {
            System.out.println("The Input is Not normal");
        } else {
            this.height = height; // Actually set the height
            System.out.println("Height set successfully");
        }
    }

    public float getHeight() {
        return this.height;
    }

    // Added missing setters and getters for other properties
    public void setColor(String color) {
        this.color = color;
    }

    public String getColor() {
        return this.color;
    }

    public void setWeight(float weight) {
        this.weight = weight;
    }

    public float getWeight() {
        return this.weight;
    }

    public void setDeskNum(int deskNum) {
        this.deskNum = deskNum;
    }

    public int getDeskNum() {
        return this.deskNum;
    }

    public void carryBag(float height, float weight, float depth) {
        // Added some functionality to this method
        System.out.println("Carrying bag of dimensions: " + height + "x" + weight + "x" + depth);
    }

    // Fixed method signature (String not string) and improved the output
    public String reportResult() {
        return "The Desk Information: Color=" + color + ", Height=" + height + 
               "m, Weight=" + weight + "kg, Desk Number=" + deskNum;
    }

    // Added main method for testing
    public static void main(String[] args) {
        Desks desk1 = new Desks();
        
        desk1.setHeight(1.2f);
        desk1.setColor("Blue");
        desk1.setWeight(15.5f);
        
        System.out.println(desk1.reportResult());
        desk1.carryBag(0.3f, 0.2f, 0.4f);
    }
}