/*
    Started by Ian Chen on 11/10/2025
    GitHub: https://github.com/IanC04
 */
package Graphs;

public record Complete(int nodes) implements Graph {

    @Override
    public int walk() {
        return walk(0);
    }

    public int walk(int node) {
        if (node < 0 || node >= nodes) {
            throw new IllegalArgumentException("Invalid position.");
        }

        int steps = 0;
        do {
            node = random.nextInt(nodes);
            steps++;
        } while (node != 0);

        return steps;
    }

    @Override
    public int hittingTime() {
        return nodes;
    }
}
