package com.algoviz.pathfinding;

import com.algoviz.core.Tickable;
import java.util.*;

/**
 * A* algorithm implementation with step-by-step visualization.
 */
public class AStarDriver implements Tickable {
    private final GridModel gridModel;
    private final Heuristic heuristic;
    private PriorityQueue<Node> openSet;
    private Set<GridModel.Point> closedSet;
    private Map<GridModel.Point, GridModel.Point> cameFrom;
    private Map<GridModel.Point, Double> gScore;
    private Map<GridModel.Point, Double> fScore;
    private boolean isRunning = false;
    private boolean isCompleted = false;
    private boolean pathFound = false;
    
    public AStarDriver(GridModel gridModel, Heuristic heuristic) {
        this.gridModel = gridModel;
        this.heuristic = heuristic;
        initialize();
    }
    
    private void initialize() {
        openSet = new PriorityQueue<>(Comparator.comparingDouble(n -> n.fScore));
        closedSet = new HashSet<>();
        cameFrom = new HashMap<>();
        gScore = new HashMap<>();
        fScore = new HashMap<>();
        
        GridModel.Point start = gridModel.getStart();
        GridModel.Point goal = gridModel.getGoal();
        
        gScore.put(start, 0.0);
        fScore.put(start, heuristic.calculate(start, goal));
        openSet.add(new Node(start, fScore.get(start)));
        
        gridModel.resetCounters();
        gridModel.clearVisualizationState();
    }
    
    @Override
    public boolean tick() {
        if (isCompleted) {
            return false;
        }
        
        isRunning = true;
        
        if (openSet.isEmpty()) {
            // No path found
            isCompleted = true;
            isRunning = false;
            return false;
        }
        
        Node current = openSet.poll();
        GridModel.Point currentPoint = current.point;
        
        // Move current node from open to closed set
        closedSet.add(currentPoint);
        gridModel.addVisitedCell(currentPoint.x, currentPoint.y);
        gridModel.incrementNodesExplored();
        
        // Check if we reached the goal
        if (currentPoint.equals(gridModel.getGoal())) {
            reconstructPath();
            isCompleted = true;
            isRunning = false;
            pathFound = true;
            return false;
        }
        
        // Explore neighbors
        List<GridModel.Point> neighbors = getNeighbors(currentPoint);
        for (GridModel.Point neighbor : neighbors) {
            if (closedSet.contains(neighbor)) {
                continue;
            }
            
            double tentativeGScore = gScore.get(currentPoint) + 1.0; // All edges have weight 1
            
            if (!gScore.containsKey(neighbor) || tentativeGScore < gScore.get(neighbor)) {
                cameFrom.put(neighbor, currentPoint);
                gScore.put(neighbor, tentativeGScore);
                fScore.put(neighbor, tentativeGScore + heuristic.calculate(neighbor, gridModel.getGoal()));
                
                // Add to open set if not already there
                if (!openSet.contains(new Node(neighbor, 0))) {
                    openSet.add(new Node(neighbor, fScore.get(neighbor)));
                    gridModel.addFrontierCell(neighbor.x, neighbor.y);
                }
            }
        }
        
        gridModel.nextStep();
        return true;
    }
    
    private List<GridModel.Point> getNeighbors(GridModel.Point point) {
        List<GridModel.Point> neighbors = new ArrayList<>();
        
        // 4-directional movement
        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};
        
        for (int i = 0; i < 4; i++) {
            int newX = point.x + dx[i];
            int newY = point.y + dy[i];
            
            if (gridModel.isValidPosition(newX, newY) && gridModel.isWalkable(newX, newY)) {
                neighbors.add(new GridModel.Point(newX, newY));
            }
        }
        
        return neighbors;
    }
    
    private void reconstructPath() {
        List<GridModel.Point> path = new ArrayList<>();
        GridModel.Point current = gridModel.getGoal();
        
        while (current != null) {
            path.add(current);
            current = cameFrom.get(current);
        }
        
        Collections.reverse(path);
        gridModel.setPath(path);
    }
    
    @Override
    public void reset() {
        isRunning = false;
        isCompleted = false;
        pathFound = false;
        initialize();
    }
    
    @Override
    public boolean isRunning() {
        return isRunning;
    }
    
    @Override
    public int getCurrentStep() {
        return gridModel.getCurrentStep();
    }
    
    @Override
    public int getTotalSteps() {
        return -1; // Unknown for pathfinding
    }
    
    private static class Node {
        GridModel.Point point;
        double fScore;
        
        Node(GridModel.Point point, double fScore) {
            this.point = point;
            this.fScore = fScore;
        }
        
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Node node = (Node) obj;
            return Objects.equals(point, node.point);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(point);
        }
    }
}
