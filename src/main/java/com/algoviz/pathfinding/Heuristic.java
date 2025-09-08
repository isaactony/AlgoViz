package com.algoviz.pathfinding;

/**
 * Interface for heuristic functions used in A* pathfinding.
 */
public interface Heuristic {
    /**
     * Calculate the heuristic distance between two points.
     * @param from Starting point
     * @param to Goal point
     * @return Heuristic distance
     */
    double calculate(GridModel.Point from, GridModel.Point to);
    
    /**
     * Get the name of this heuristic.
     * @return Heuristic name
     */
    String getName();
}
