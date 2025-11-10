/*
    Started by Ian Chen on 11/10/2025
    GitHub: https://github.com/IanC04
 */
package Graphs;

public record BoundedLine(int n) implements Graph {

    @Override
    public int walk() {
        return walk(0);
    }

    public int walk(int position) {
        if (position < 0 || position >= n) {
            throw new IndexOutOfBoundsException("Invalid position.");
        }

        int steps = 0;
        do {
            if (position == n - 1) {
                position -= 1;
            } else if (position == 0) {
                position += 1;
            } else {
                position += random.nextBoolean() ? 1 : -1;
            }
            steps++;
        } while (position > 0);

        return steps;
    }

    @Override
    public int hittingTime() {
        return 2 * (n - 1);
    }
}
