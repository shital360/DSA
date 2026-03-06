import java.util.*;

public class HeuristicOptimizer {

    public static List<TouristSpot> selectSpots(List<TouristSpot> spots, double budget) {
        
        // Sort by value (rating per dollar) in descending order
        spots.sort((a, b) -> 
            Double.compare(b.getRating() / b.getEntryFee(), a.getRating() / a.getEntryFee()));
        
        List<TouristSpot> selected = new ArrayList<>();
        double totalCost = 0;
        
        for (TouristSpot spot : spots) {
            if (totalCost + spot.getEntryFee() <= budget) {
                selected.add(spot);
                totalCost += spot.getEntryFee();
            }
        }
        
        return selected;
    }

    public static void main(String[] args) {
        List<TouristSpot> spots = new ArrayList<>();
        
        // Add your tourist spots here
        spots.add(new TouristSpot("Swayambhunath", "Kathmandu", 5.00, 4));
        spots.add(new TouristSpot("Boudhanath Stupa", "Kathmandu", 8.00, 5));
        spots.add(new TouristSpot("Patan Durbar Square", "Lalitpur", 15.00, 5));
        spots.add(new TouristSpot("Pashupatinath", "Kathmandu", 10.00, 5));
        spots.add(new TouristSpot("Bhaktapur Durbar Square", "Bhaktapur", 18.00, 5));
        
        double budget = 100.0;
        List<TouristSpot> selectedSpots = selectSpots(spots, budget);
        
        System.out.println("Selected Tourist Spots within Budget:");
        for (TouristSpot spot : selectedSpots) {
            System.out.println("- " + spot);
        }
    }
}