from collections import defaultdict
from math import gcd

def max_points_on_line(customer_locations):
    if len(customer_locations) <= 2:
        return len(customer_locations)

    max_points = 0

    for i in range(len(customer_locations)):
        slopes = defaultdict(int)
        same_point = 1  # base point itself

        x1, y1 = customer_locations[i]

        for j in range(i + 1, len(customer_locations)):
            x2, y2 = customer_locations[j]

            dx = x2 - x1
            dy = y2 - y1

            if dx == 0 and dy == 0:
                same_point += 1
            else:
                g = gcd(dx, dy)
                dx //= g
                dy //= g
                slopes[(dx, dy)] += 1

        current_max = same_point
        for count in slopes.values():
            current_max = max(current_max, count + same_point)

        max_points = max(max_points, current_max)

    return max_points

# Example input
customer_locations = [[1,1],[2,2],[3,3],[4,5],[5,7]]
print("Maximum homes covered by one repeater:", max_points_on_line(customer_locations))

# Test Example 1
customer_locations = [[1,1], [2,2], [3,3]]
print(max_points_on_line(customer_locations))  # Should print 3

# Test Example 2
customer_locations = [[1,1],[3,2],[5,3],[4,1],[2,3],[1,4]]
print(max_points_on_line(customer_locations))  # Should print 4
