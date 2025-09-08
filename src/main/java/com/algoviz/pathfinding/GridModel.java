package com.algoviz.pathfinding;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Model representing a grid for pathfinding visualization.
 */
public class GridModel {
    public enum CellType {
        EMPTY, WALL, START, GOAL, FRONTIER, VISITED, PATH
    }
    
    private CellType[][] grid;
    private int startX, startY;
    private int goalX, goalY;
    private int width, height;
    private int nodesExplored = 0;
    private int pathLength = 0;
    private int currentStep = 0;
    
    // Visualization state
    private List<Point> frontierCells = new ArrayList<>();
    private List<Point> visitedCells = new ArrayList<>();
    private List<Point> pathCells = new ArrayList<>();
    
    public GridModel(int width, int height) {
        this.width = width;
        this.height = height;
        this.grid = new CellType[height][width];
        initializeGrid();
    }
    
    private void initializeGrid() {
        // Initialize all cells as empty
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                grid[y][x] = CellType.EMPTY;
            }
        }
        
        // Set start and goal positions
        startX = 0;
        startY = 0;
        goalX = width - 1;
        goalY = height - 1;
        
        grid[startY][startX] = CellType.START;
        grid[goalY][goalX] = CellType.GOAL;
        
        resetCounters();
    }
    
    public void generateRandomWalls(double wallProbability) {
        Random random = new Random();
        
        // Clear existing walls
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (grid[y][x] == CellType.WALL) {
                    grid[y][x] = CellType.EMPTY;
                }
            }
        }
        
        // Generate random walls
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (grid[y][x] == CellType.EMPTY && random.nextDouble() < wallProbability) {
                    grid[y][x] = CellType.WALL;
                }
            }
        }
        
        // Ensure start and goal are not walls
        grid[startY][startX] = CellType.START;
        grid[goalY][goalX] = CellType.GOAL;
        
        resetCounters();
    }
    
    public void reset() {
        initializeGrid();
        resetCounters();
        clearVisualizationState();
    }
    
    public void resetCounters() {
        nodesExplored = 0;
        pathLength = 0;
        currentStep = 0;
    }
    
    public void clearVisualizationState() {
        frontierCells.clear();
        visitedCells.clear();
        pathCells.clear();
    }
    
    // Grid access methods
    public CellType getCell(int x, int y) {
        if (isValidPosition(x, y)) {
            return grid[y][x];
        }
        return CellType.WALL; // Treat out-of-bounds as walls
    }
    
    public void setCell(int x, int y, CellType type) {
        if (isValidPosition(x, y)) {
            grid[y][x] = type;
        }
    }
    
    public boolean isValidPosition(int x, int y) {
        return x >= 0 && x < width && y >= 0 && y < height;
    }
    
    public boolean isWalkable(int x, int y) {
        CellType cell = getCell(x, y);
        return cell == CellType.EMPTY || cell == CellType.START || cell == CellType.GOAL;
    }
    
    // Start/Goal management
    public void setStart(int x, int y) {
        if (isValidPosition(x, y) && isWalkable(x, y)) {
            grid[startY][startX] = CellType.EMPTY;
            startX = x;
            startY = y;
            grid[startY][startX] = CellType.START;
        }
    }
    
    public void setGoal(int x, int y) {
        if (isValidPosition(x, y) && isWalkable(x, y)) {
            grid[goalY][goalX] = CellType.EMPTY;
            goalX = x;
            goalY = y;
            grid[goalY][goalX] = CellType.GOAL;
        }
    }
    
    public Point getStart() {
        return new Point(startX, startY);
    }
    
    public Point getGoal() {
        return new Point(goalX, goalY);
    }
    
    // Visualization state management
    public void addFrontierCell(int x, int y) {
        Point cell = new Point(x, y);
        if (!frontierCells.contains(cell)) {
            frontierCells.add(cell);
        }
    }
    
    public void addVisitedCell(int x, int y) {
        Point cell = new Point(x, y);
        if (!visitedCells.contains(cell)) {
            visitedCells.add(cell);
        }
    }
    
    public void setPath(List<Point> path) {
        pathCells.clear();
        pathCells.addAll(path);
        pathLength = path.size();
    }
    
    public void nextStep() {
        currentStep++;
    }
    
    // Getters
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public int getNodesExplored() { return nodesExplored; }
    public int getPathLength() { return pathLength; }
    public int getCurrentStep() { return currentStep; }
    
    public List<Point> getFrontierCells() { return new ArrayList<>(frontierCells); }
    public List<Point> getVisitedCells() { return new ArrayList<>(visitedCells); }
    public List<Point> getPathCells() { return new ArrayList<>(pathCells); }
    
    public void incrementNodesExplored() {
        nodesExplored++;
    }
    
    // Point class for coordinates
    public static class Point {
        public final int x, y;
        
        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
        
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Point point = (Point) obj;
            return x == point.x && y == point.y;
        }
        
        @Override
        public int hashCode() {
            return 31 * x + y;
        }
        
        @Override
        public String toString() {
            return "(" + x + ", " + y + ")";
        }
    }
}
