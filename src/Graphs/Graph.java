package Graphs;

import java.util.Random;

public interface Graph {

    /**
     * Used for simulation
     */
    Random random = new Random();

    int walk();

    int hittingTime();
}
