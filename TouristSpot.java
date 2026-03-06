public class TouristSpot {
    // Instance variables
    private String name;
    private String location;
    private double entryFee;
    private int rating;
    
    // Constructor
    public TouristSpot(String name, String location, double entryFee, int rating) {
        this.name = name;
        this.location = location;
        this.entryFee = entryFee;
        this.rating = rating;
    }
    
    // Getter methods
    public String getName() {
        return name;
    }
    
    public String getLocation() {
        return location;
    }
    
    public double getEntryFee() {
        return entryFee;
    }
    
    public int getRating() {
        return rating;
    }
    
    // Method to display info
    public void displayInfo() {
        System.out.println("Tourist Spot: " + name);
        System.out.println("Location: " + location);
        System.out.println("Entry Fee: $" + entryFee);
        System.out.println("Rating: " + rating + "/5");
    }
    
    // toString method for easy printing
    @Override
    public String toString() {
        return name + " (" + location + ") - Fee: $" + entryFee + ", Rating: " + rating + "/5";
    }
    
    // Main method - required to run the program
    public static void main(String[] args) {
        // Create tourist spot objects
        TouristSpot spot1 = new TouristSpot("Pashupatinath Temple", "Kathmandu", 10.0, 5);
        TouristSpot spot2 = new TouristSpot("Pokhara Lake", "Pokhara", 5.0, 4);
        
        // Display information
        spot1.displayInfo();
        System.out.println();
        spot2.displayInfo();
    }
}