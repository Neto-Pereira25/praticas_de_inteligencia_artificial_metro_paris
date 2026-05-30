package model;

public class Connection {

    private final String destination;
    private final int distance;
    private final String line;

    public Connection(String destination, int distance, String line) {
        this.destination = destination;
        this.distance = distance;
        this.line = line;
    }

    public String getDestination() {
        return destination;
    }

    public int getDistance() {
        return distance;
    }

    public String getLine() {
        return line;
    }
}
