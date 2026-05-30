package service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import model.Connection;

public class MetroMap {

    private final Map<String, List<Connection>> graph = new HashMap<>();

    public MetroMap() {

        // Linha Azul
        addConnection("E1", "E2", 11, "AZUL");
        addConnection("E2", "E3", 9, "AZUL");
        addConnection("E3", "E4", 7, "AZUL");
        addConnection("E4", "E5", 14, "AZUL");
        addConnection("E5", "E6", 3, "AZUL");

        // Linha Amarela
        addConnection("E10", "E2", 4, "AMARELA");
        addConnection("E2", "E9", 11, "AMARELA");
        addConnection("E9", "E8", 10, "AMARELA");
        addConnection("E8", "E5", 33, "AMARELA");
        addConnection("E5", "E7", 2, "AMARELA");

        // Linha Vermelha
        addConnection("E11", "E9", 14, "VERMELHA");
        addConnection("E9", "E3", 10, "VERMELHA");
        addConnection("E3", "E13", 19, "VERMELHA");
        addConnection("E13", "E14", 5, "VERMELHA");

        // Linha Verde
        addConnection("E12", "E8", 7, "VERDE");
        addConnection("E8", "E4", 16, "VERDE");
        addConnection("E4", "E13", 12, "VERDE");
    }

    private void addConnection(
            String origin,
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
