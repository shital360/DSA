import java.util.*;

// TouristSpot class
class TouristSpot {
    String name;
    String location;
    double entryFee;
    int rating;

    public TouristSpot(String name, String location, double entryFee, int rating) {
        this.name = name;
        this.location = location;
        this.entryFee = entryFee;
        this.rating = rating;
    }

    @Override
    public String toString() {
        return String.format(
            "%s (%s) - Fee: $%.2f, Rating: %d/5",
            name, location, entryFee, rating
        );
    }
}

// Main class (FILE NAME MUST MATCH THIS)
public class GreedyOptimizer {

    // Greedy algorithm: choose lowest entry fee first
    public static List<TouristSpot> selectSpots(List<TouristSpot> spots, double budget) {
        spots.sort(Comparator.comparingDouble(s -> s.entryFee));

        List<TouristSpot> selected = new ArrayList<>();
        double totalCost = 0;

        for (TouristSpot spot : spots) {
            if (totalCost + spot.entryFee <= budget) {
                selected.add(spot);
                totalCost += spot.entryFee;
            }
        }
        return selected;
    }

    public static void main(String[] args) {

        List<TouristSpot> spots = new ArrayList<>();
        spots.add(new TouristSpot("Pashupatinath Temple", "Kathmandu", 10.0, 5));
        spots.add(new TouristSpot("Swayambhunath", "Kathmandu", 5.0, 4));
        spots.add(new TouristSpot("Boudhanath Stupa", "Kathmandu", 8.0, 5));
        spots.add(new TouristSpot("Patan Durbar Square", "Lalitpur", 15.0, 5));
        spots.add(new TouristSpot("Bhaktapur Durbar Square", "Bhaktapur", 20.0, 5));
        spots.add(new TouristSpot("Nagarkot Viewpoint", "Nagarkot", 12.0, 4));

        double budget = 40.0;

        System.out.println("Budget: $" + budget);
        System.out.println("\nAvailable Tourist Spots:");
        for (TouristSpot spot : spots) {
            System.out.println("- " + spot);
        }

        List<TouristSpot> selectedSpots = selectSpots(new ArrayList<>(spots), budget);

        System.out.println("\n=== Selected Tourist Spots (Greedy Approach) ===");
        double totalSpent = 0;

        for (TouristSpot spot : selectedSpots) {
            System.out.println("✓ " + spot);
            totalSpent += spot.entryFee;
        }

        System.out.println("\nTotal Spent: $" + totalSpent);
        System.out.println("Remaining Budget: $" + (budget - totalSpent));
    }
}
