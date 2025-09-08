package com.algoviz.pathfinding;

/**
 * Manhattan distance heuristic for A* pathfinding.
 * Calculates distance as |x1-x2| + |y1-y2|.
 */
public class ManhattanHeuristic implements Heuristic {
    @Override
    public double calculate(GridModel.Point from, GridModel.Point to) {
        return Math.abs(from.x - to.x) + Math.abs(from.y - to.y);
    }
    
    @Override
    public String getName() {
        return "Manhattan";
    }
}
