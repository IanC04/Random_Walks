import Graphs.*;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Simulator {

    public static void main(String[] args) throws InterruptedException {
        while (true) {
            start();
            Thread.sleep(1_000);
        }
    }

    private static void start() {
        final Graph graph = getGraph();

        final double epsilon = 0.01;
        final int trials = (int) Math.pow(epsilon, -2);
        final int[] results = new int[trials];
        for (int i = 0; i < trials; i++) {
            results[i] = graph.walk();
        }

        double average = Arrays.stream(results).average().orElse(-1.0);
        System.out.println("Simulated Steps: " + average);
        System.out.println("Expected Steps: " + graph.hittingTime());
    }

    private static int getNumber(Scanner scanner) {
        while (true) {
            try {
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number: ");
                scanner.nextLine();
            }
        }
    }

    private static Graph getGraph() {
        final Scanner scanner = new Scanner(System.in);
        System.out.println("--- Select a Walk ---");
        System.out.println("1: Hypercube");
        System.out.println("2: Bounded Line");
        System.out.println("3: Unbounded Line");
        System.out.println("4: Complete Graph");
        System.out.println("5: Complete Bipartite Graph");
        System.out.println("6: Loop Graph");
        System.out.print("Enter your choice: ");

        Graph graph = null;
        while (graph == null) {
            int graphType = getNumber(scanner);

            graph = switch (graphType) {
                case 1 -> {
                    System.out.print("Pick the number of dimensions to simulate: ");
                    final int dimensions = getNumber(scanner);
                    yield new Hypercube(dimensions);
                }
                case 2 -> {
                    System.out.print("Pick the number of nodes to simulate: ");
                    final int nodes = getNumber(scanner);
                    yield new BoundedLine(nodes);
                }
                case 3 -> new UnboundedLine();
                case 4 -> {
                    System.out.print("Pick the number of nodes to simulate: ");
                    final int nodes = getNumber(scanner);
                    yield new Complete(nodes);
                }
                case 5 -> {
                    System.out.print("Pick the number of left nodes to simulate: ");
                    final int nodes = getNumber(scanner);
                    yield new Bipartite(nodes * 2);
                }
                case 6 -> {
                    System.out.print("Pick the number of nodes to simulate: ");
                    final int nodes = getNumber(scanner);
                    yield new Loop(nodes);
                }
                default -> null;
            };
        }

        return graph;
    }
}