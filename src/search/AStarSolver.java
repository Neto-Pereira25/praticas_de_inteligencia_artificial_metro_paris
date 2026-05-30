package search;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

import model.Connection;
import model.MetroState;
import service.HeuristicMatrix;
import service.MetroMap;

public class AStarSolver {

    private final MetroMap map;
    private final HeuristicMatrix heuristic;

    public AStarSolver(MetroMap map, HeuristicMatrix heuristic) {
        this.map = map;
        this.heuristic = heuristic;
    }

    public MetroState solve(String start, String goal) {

        PriorityQueue<MetroState> open = new PriorityQueue<>();

        Map<String, Double> bestCosts = new HashMap<>();

        MetroState initial = new MetroState(start);

        initial.setG(0);
        initial.setH(heuristic.get(start, goal));
        initial.setF(initial.getH());

        open.add(initial);

        bestCosts.put(start, 0.0);

        while (!open.isEmpty()) {

            MetroState current = open.poll();

            if (current.getStation().equals(goal)) {
                return current;
            }

            for (Connection connection : map.getConnections(
                    current.getStation())) {

                double moveCost = connection.getDistance() * 2;

                double changeLineCost = 0;

                if (current.getCurrentLine() != null &&
                        !current.getCurrentLine()
                                .equals(connection.getLine())) {

                    changeLineCost = 5;
                }

                double newCost = current.getG()
                        + moveCost
                        + changeLineCost;

                String nextStation = connection.getDestination();

                if (newCost < bestCosts.getOrDefault(
                        nextStation,
                        Double.MAX_VALUE)) {

                    MetroState neighbor = new MetroState(nextStation);

                    neighbor.setParent(current);

                    neighbor.setCurrentLine(
                            connection.getLine());

                    neighbor.setG(newCost);

                    neighbor.setH(
                            heuristic.get(
                                    nextStation,
                                    goal));

                    neighbor.setF(
                            neighbor.getG()
                                    + neighbor.getH());

                    bestCosts.put(
                            nextStation,
                            newCost);

                    open.add(neighbor);
                }
            }
        }

        return null;
    }
}
