package com.algoviz.pathfinding;

/**
 * Euclidean distance heuristic for A* pathfinding.
 * Calculates straight-line distance between two points.
 */
public class EuclideanHeuristic implements Heuristic {
    @Override
    public double calculate(GridModel.Point from, GridModel.Point to) {
        int dx = from.x - to.x;
        int dy = from.y - to.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
    
    @Override
    public String getName() {
        return "Euclidean";
    }
}
