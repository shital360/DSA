import java.util.HashMap;
import java.util.Map;

public class max_points {

    public static int maxPointsOnLine(int[][] customerLocations) {
        int n = customerLocations.length;
        if (n <= 2) return n;

        int maxPoints = 0;

        for (int i = 0; i < n; i++) {
            Map<String, Integer> slopes = new HashMap<>();
            int samePoint = 1;

            int x1 = customerLocations[i][0];
            int y1 = customerLocations[i][1];

            for (int j = i + 1; j < n; j++) {
                int x2 = customerLocations[j][0];
                int y2 = customerLocations[j][1];

                int dx = x2 - x1;
                int dy = y2 - y1;

             
                if (dx == 0 && dy == 0) {
                    samePoint++;
                } else {
                    int g = gcd(dx, dy);
                    dx /= g;
                    dy /= g;

                    
                    if (dx < 0) {
                        dx = -dx;
                        dy = -dy;
                    } else if (dx == 0) {
                        dy = 1;
                    } else if (dy == 0) {
                        dx = 1;
                    }

                    String slopeKey = dx + "," + dy;
                    slopes.put(slopeKey, slopes.getOrDefault(slopeKey, 0) + 1);
                }
            }

            int currentMax = samePoint;
            for (int count : slopes.values()) {
                currentMax = Math.max(currentMax, count + samePoint);
            }

            maxPoints = Math.max(maxPoints, currentMax);
        }

        return maxPoints;
    }

  
    private static int gcd(int a, int b) {
        if (b == 0) return Math.abs(a);
        return gcd(b, a % b);
    }

    
    public static void main(String[] args) {

        int[][] customers1 = {{1,1},{2,2},{3,3},{4,5},{5,7}};
        System.out.println("Maximum homes covered by one repeater: "
                + maxPointsOnLine(customers1));

        int[][] customers2 = {{1,1},{2,2},{3,3}};
        System.out.println(maxPointsOnLine(customers2)); 

        int[][] customers3 = {{1,1},{3,2},{5,3},{4,1},{2,3},{1,4}};
        System.out.println(maxPointsOnLine(customers3)); 
    }
}