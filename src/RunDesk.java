public class RunDesk {
    public static void main(String[] args) {
        // Creating a Desks object
        Desks desk1 = new Desks();

        // Setting properties using setters
        desk1.setHeight(1.2f);
        desk1.setColor("Blue");
        desk1.setWeight(15.5f);
        desk1.setDeskNum(101);  // Example desk number
        
        // Displaying the result using reportResult method
        System.out.println(desk1.reportResult());
        
        // Calling the carryBag method
        desk1.carryBag(0.3f, 0.2f, 0.4f);
    }
}
