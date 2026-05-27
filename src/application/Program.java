package application;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import model.MetroState;
import search.AStarSolver;
import service.MetroMap;

public class Program {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        MetroMap map = new MetroMap();

        System.out.print("Origem: ");
        String origin = sc.nextLine();

        System.out.print("Destino: ");
        String destination = sc.nextLine();

        Map<String, Integer> heuristic = new HashMap<>();

        heuristic.put("E1", 40);
        heuristic.put("E2", 35);
        heuristic.put("E3", 30);
        heuristic.put("E4", 20);
        heuristic.put("E5", 15);
        heuristic.put("E6", 10);
        heuristic.put("E7", 12);
        heuristic.put("E8", 18);
        heuristic.put("E9", 16);
        heuristic.put("E10", 25);
        heuristic.put("E11", 0);
        heuristic.put("E12", 9);
        heuristic.put("E13", 14);
        heuristic.put("E14", 20);

        AStarSolver solver = new AStarSolver(map, heuristic);

        MetroState solution = solver.solve(origin, destination);

        if (solution != null) {

            System.out.println("\nCaminho encontrado:");

            System.out.println(solution.buildPath());

            System.out.println("Tempo total: "
                    + solution.getG()
                    + " minutos");

        } else {
            System.out.println("Nenhum caminho encontrado.");
        }

        sc.close();
    }
}
