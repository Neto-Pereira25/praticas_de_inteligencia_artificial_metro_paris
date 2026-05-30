package util;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import model.MetroState;
import search.AStarSolver;

public class AllRoutesGenerator {
    private static final List<String> STATIONS = List.of(
            "E1", "E2", "E3", "E4", "E5", "E6", "E7",
            "E8", "E9", "E10", "E11", "E12", "E13", "E14");

    private final AStarSolver solver;

    public AllRoutesGenerator(AStarSolver solver) {
        this.solver = solver;
    }

    public void generateCsv(String fileName) throws IOException {

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(fileName))) {

            writer.write("Origem;Destino;Tempo(min);Caminho");
            writer.newLine();

            int totalRoutes = 0;

            for (String origin : STATIONS) {

                for (String destination : STATIONS) {

                    if (origin.equals(destination)) {
                        continue;
                    }

                    MetroState solution = solver.solve(
                            origin,
                            destination);

                    if (solution != null) {

                        totalRoutes++;

                        writer.write(
                                origin + ";" +
                                        destination + ";" +
                                        solution.getG() + ";" +
                                        String.join(
                                                "->",
                                                solution.buildPath()));

                        writer.newLine();
                    }
                }
            }

            System.out.println("CSV gerado com sucesso!");
            System.out.println("Total de rotas: " + totalRoutes);
        }
    }
}
