package service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import model.Connection;

public class MetroMap {

    private final Map<String, List<Connection>> graph = new HashMap<>();

    public MetroMap() {

        addConnection("E1", "E2", 11, "AZUL");
        addConnection("E2", "E3", 9, "AZUL");
        addConnection("E2", "E9", 11, "AMARELA");
        addConnection("E2", "E10", 4, "VERDE");
        addConnection("E3", "E4", 7, "AZUL");
        addConnection("E3", "E9", 10, "AMARELA");
        addConnection("E3", "E13", 19, "ROXA");
        addConnection("E4", "E5", 14, "AZUL");
        addConnection("E4", "E8", 16, "VERMELHA");
        addConnection("E4", "E13", 12, "ROXA");
        addConnection("E5", "E6", 3, "AZUL");
        addConnection("E5", "E7", 2, "VERMELHA");
        addConnection("E5", "E8", 33, "VERMELHA");
        addConnection("E8", "E9", 10, "AMARELA");
        addConnection("E8", "E12", 7, "VERDE");
        addConnection("E9", "E11", 14, "AMARELA");
        addConnection("E13", "E14", 5, "ROXA");
    }

    private void addConnection(String origin,
            String destination,
            int distance,
            String line) {

        graph.putIfAbsent(origin, new ArrayList<>());
        graph.putIfAbsent(destination, new ArrayList<>());

        graph.get(origin)
                .add(new Connection(destination, distance, line));

        graph.get(destination)
                .add(new Connection(origin, distance, line));
    }

    public List<Connection> getConnections(String station) {
        return graph.getOrDefault(station, new ArrayList<>());
    }
}
