/*
    Started by Ian Chen on 11/10/2025
    GitHub: https://github.com/IanC04
 */
package Graphs;

public record UnboundedLine() implements Graph {

    @Override
    public int walk() {
        return walk(0);
    }

    public int walk(int position) {
        int steps = 0;
        do {
            position += random.nextBoolean() ? 1 : -1;
            steps++;
        } while (position != 0);

        return steps;
    }

    @Override
    public int hittingTime() {
        return Integer.MAX_VALUE;
    }
}
