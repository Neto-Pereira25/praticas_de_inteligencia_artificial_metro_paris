package service;

import java.util.HashMap;
import java.util.Map;

public class HeuristicMatrix {
    private final Map<String, Map<String, Integer>> matrix = new HashMap<>();

    public HeuristicMatrix() {

        put("E1", new int[] { 0, 11, 20, 27, 40, 43, 39, 28, 18, 10, 18, 30, 30, 32 });
        put("E2", new int[] { 11, 0, 9, 16, 29, 32, 28, 19, 11, 4, 17, 23, 21, 24 });
        put("E3", new int[] { 20, 9, 0, 7, 20, 22, 19, 15, 10, 11, 21, 21, 13, 18 });
        put("E4", new int[] { 27, 16, 7, 0, 13, 16, 12, 13, 13, 18, 26, 21, 11, 17 });
        put("E5", new int[] { 40, 29, 20, 13, 0, 3, 2, 21, 25, 31, 38, 27, 16, 20 });
        put("E6", new int[] { 43, 32, 22, 16, 3, 0, 4, 23, 28, 33, 41, 30, 17, 20 });
        put("E7", new int[] { 39, 28, 19, 12, 2, 4, 0, 22, 25, 29, 38, 28, 13, 17 });
        put("E8", new int[] { 28, 19, 15, 13, 21, 23, 22, 0, 9, 22, 18, 7, 25, 30 });
        put("E9", new int[] { 18, 11, 10, 13, 25, 28, 25, 9, 0, 13, 12, 12, 23, 28 });
        put("E10", new int[] { 10, 4, 11, 18, 31, 33, 29, 22, 13, 0, 20, 27, 20, 23 });
        put("E11", new int[] { 18, 17, 21, 26, 38, 41, 38, 18, 12, 20, 0, 15, 35, 39 });
        put("E12", new int[] { 30, 23, 21, 21, 27, 30, 28, 7, 12, 27, 15, 0, 31, 37 });
        put("E13", new int[] { 30, 21, 13, 11, 16, 17, 13, 25, 23, 20, 35, 31, 0, 5 });
        put("E14", new int[] { 32, 24, 18, 17, 20, 20, 17, 30, 28, 23, 39, 37, 5, 0 });
    }

    private void put(String station, int[] values) {

        String[] stations = {
                "E1", "E2", "E3", "E4", "E5", "E6", "E7",
                "E8", "E9", "E10", "E11", "E12", "E13", "E14"
        };

        Map<String, Integer> row = new HashMap<>();

        for (int i = 0; i < stations.length; i++) {
            row.put(stations[i], values[i]);
        }

        matrix.put(station, row);
    }

    public int get(String current, String goal) {
        return matrix.get(current).get(goal);
    }
}
