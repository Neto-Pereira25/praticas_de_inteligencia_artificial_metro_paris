package search;

import java.util.HashSet;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

import model.Connection;
import model.MetroState;
import service.MetroMap;

public class AStarSolver {

    private final MetroMap map;

    private final Map<String, Integer> heuristic;

    public AStarSolver(MetroMap map,
            Map<String, Integer> heuristic) {

        this.map = map;
        this.heuristic = heuristic;
    }

    public MetroState solve(String start,
            String goal) {

        PriorityQueue<MetroState> open = new PriorityQueue<>();

        Set<String> closed = new HashSet<>();

        MetroState initial = new MetroState(start);

        initial.setG(0);
        initial.setH(heuristic.get(start));
        initial.setF(initial.getH());

        open.add(initial);

        while (!open.isEmpty()) {

            MetroState current = open.poll();

            if (current.getStation().equals(goal)) {
                return current;
            }

            closed.add(current.getStation());

            for (Connection connection : map.getConnections(current.getStation())) {

                String nextStation = connection.getDestination();

                if (!closed.contains(nextStation)) {
                    MetroState neighbor = new MetroState(nextStation);

                    double travelTime = connection.getDistance() * 2;

                    double lineChangeCost = 0;

                    if (current.getCurrentLine() != null &&
                            !current.getCurrentLine().equals(connection.getLine())) {

                        lineChangeCost = 5;
                    }

                    double g = current.getG()
                            + travelTime
                            + lineChangeCost;

                    neighbor.setParent(current);

                    neighbor.setCurrentLine(connection.getLine());

                    neighbor.setG(g);

                    neighbor.setH(heuristic.get(nextStation));

                    neighbor.setF(neighbor.getG() + neighbor.getH());

                    open.add(neighbor);
                }
            }
        }

        return null;
    }
}
