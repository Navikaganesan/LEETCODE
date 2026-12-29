// Practice | https://leetcode.com/problems/distance-between-bus-stops/
class Solution {
    public int distanceBetweenBusStops(int[] distance, int start, int destination) {
        int n = distance.length;
        int first = 0;
        int second = 0;
        for (int i = start; i != destination; i = (i + 1) % n)
            first += distance[i];
        for (int i = destination; i != start; i = (i + 1) % n)
            second += distance[i];
        return Math.min(first, second);
    }
}
