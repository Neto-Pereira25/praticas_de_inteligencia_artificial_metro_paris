package application;

import java.io.IOException;
import java.util.Scanner;

import model.MetroState;
import search.AStarSolver;
import service.HeuristicMatrix;
import service.MetroMap;
import util.AllRoutesGenerator;

public class Program {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        MetroMap map = new MetroMap();
        HeuristicMatrix heuristic = new HeuristicMatrix();

        AStarSolver solver = new AStarSolver(map, heuristic);

        int option;

        do {
            System.out.println("\n==============================");
            System.out.println("     METRÔ DE PARIS - A*");
            System.out.println("==============================");
            System.out.println("1 - Buscar rota");
            System.out.println("2 - Gerar CSV com todas as rotas");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");

            option = Integer.parseInt(sc.nextLine());

            switch (option) {
                case 1:
                    System.out.print("\nOrigem: ");
                    String origin = sc.nextLine().toUpperCase();

                    System.out.print("Destino: ");
                    String destination = sc.nextLine().toUpperCase();

                    MetroState solution = solver.solve(origin, destination);

                    if (solution == null) {
                        System.out.println("\nNenhum caminho encontrado.");
                    } else {
                        System.out.println("\n===== RESULTADO =====");

                        System.out.println("Caminho: " + String.join(" -> ", solution.buildPath()));

                        System.out.println("Tempo total: " + solution.getG() + " minutos");
                    }

                    break;

                case 2:

                    try {
                        AllRoutesGenerator generator = new AllRoutesGenerator(solver);

                        generator.generateCsv("rotas_metro_paris.csv");

                        System.out.println("\nArquivo gerado com sucesso!");

                        System.out.println("Arquivo: rotas_metro_paris.csv");

                    } catch (IOException e) {
                        System.out.println("\nErro ao gerar CSV.");

                        e.printStackTrace();
                    }

                    break;

                case 0:
                    System.out.println("\nEncerrando aplicação...");
                    break;

                default:
                    System.out.println("\nOpção inválida.");
            }
        } while (option != 0);

        sc.close();
    }
}
