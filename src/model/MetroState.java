package model;

import java.util.ArrayList;
import java.util.List;

public class MetroState implements Comparable<MetroState> {

    private String station;
    private MetroState parent;

    private double g;
    private double h;
    private double f;

    private String currentLine;

    public MetroState(String station) {
        this.station = station;
    }

    public String getStation() {
        return station;
    }

    public MetroState getParent() {
        return parent;
    }

    public void setParent(MetroState parent) {
        this.parent = parent;
    }

    public double getG() {
        return g;
    }

    public void setG(double g) {
        this.g = g;
    }

    public double getH() {
        return h;
    }

    public void setH(double h) {
        this.h = h;
    }

    public double getF() {
        return f;
    }

    public void setF(double f) {
        this.f = f;
    }

    public String getCurrentLine() {
        return currentLine;
    }

    public void setCurrentLine(String currentLine) {
        this.currentLine = currentLine;
    }

    @Override
    public int compareTo(MetroState other) {
        return Double.compare(this.f, other.f);
    }

    public List<String> buildPath() {

        List<String> path = new ArrayList<>();

        MetroState current = this;

        while (current != null) {
            path.add(0, current.station);
            current = current.parent;
        }

        return path;
    }
}
