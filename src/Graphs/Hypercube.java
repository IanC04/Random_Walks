/*
    Started by Ian Chen on 11/10/2025
    GitHub: https://github.com/IanC04
 */
package Graphs;

public record Hypercube(int dimensions) implements Graph {

    @Override
    public int walk() {
        return walk(new int[dimensions]);
    }

    public int walk(int[] position) {
        if (position.length != dimensions) {
            throw new IllegalArgumentException("Invalid position.");
        }

        int steps = 0;
        int nonZeros = 0;
        do {
            int index = random.nextInt(dimensions);
            position[index] ^= 1;
            nonZeros += position[index] == 1 ? 1 : -1;
            steps++;
        } while (nonZeros > 0);

        return steps;
    }

    @Override
    public int hittingTime() {
        return (int) Math.pow(2, dimensions);
    }
}
