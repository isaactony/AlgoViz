package com.algoviz.pathfinding;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * Canvas for visualizing pathfinding algorithms on a grid.
 */
public class PathfindingCanvas extends JPanel {
    private GridModel gridModel;
    private static final int CELL_SIZE = 30;
    private static final int PADDING = 250; // Increased to avoid legend overlap
    
    // Colors for different cell types
    private static final Color EMPTY_COLOR = new Color(248, 249, 250); // Light gray
    private static final Color WALL_COLOR = new Color(52, 58, 64); // Dark gray
    private static final Color START_COLOR = new Color(40, 167, 69); // Green
    private static final Color GOAL_COLOR = new Color(220, 53, 69); // Red
    private static final Color FRONTIER_COLOR = new Color(255, 193, 7); // Yellow
    private static final Color VISITED_COLOR = new Color(23, 162, 184); // Cyan
    private static final Color PATH_COLOR = new Color(111, 66, 193); // Purple
    private static final Color GRID_COLOR = new Color(206, 212, 218); // Light gray
    
    public PathfindingCanvas() {
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(800, 600));
        
        // Add mouse listener for interactive grid editing
        addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mousePressed(java.awt.event.MouseEvent e) {
                handleMouseClick(e);
            }
        });
        
        // Add mouse motion listener for dragging
        addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            @Override
            public void mouseDragged(java.awt.event.MouseEvent e) {
                handleMouseDrag(e);
            }
        });
    }
    
    public void setGridModel(GridModel gridModel) {
        this.gridModel = gridModel;
        repaint();
    }
    
    private void handleMouseClick(java.awt.event.MouseEvent e) {
        if (gridModel == null) return;
        
        Point clickPoint = e.getPoint();
        int gridX = (clickPoint.x - PADDING) / CELL_SIZE;
        int gridY = (clickPoint.y - PADDING) / CELL_SIZE;
        
        if (gridModel.isValidPosition(gridX, gridY)) {
            GridModel.CellType currentType = gridModel.getCell(gridX, gridY);
            
            if (e.getButton() == java.awt.event.MouseEvent.BUTTON1) {
                // Left click: toggle wall
                if (currentType == GridModel.CellType.WALL) {
                    gridModel.setCell(gridX, gridY, GridModel.CellType.EMPTY);
                } else if (currentType == GridModel.CellType.EMPTY) {
                    gridModel.setCell(gridX, gridY, GridModel.CellType.WALL);
                }
            } else if (e.getButton() == java.awt.event.MouseEvent.BUTTON3) {
                // Right click: set start/goal
                if (currentType == GridModel.CellType.EMPTY) {
                    // Cycle through start -> goal -> empty
                    if (currentType == GridModel.CellType.EMPTY) {
                        gridModel.setStart(gridX, gridY);
                    }
                }
            }
            
            repaint();
        }
    }
    
    private void handleMouseDrag(java.awt.event.MouseEvent e) {
        if (gridModel == null) return;
        
        Point clickPoint = e.getPoint();
        int gridX = (clickPoint.x - PADDING) / CELL_SIZE;
        int gridY = (clickPoint.y - PADDING) / CELL_SIZE;
        
        if (gridModel.isValidPosition(gridX, gridY) && gridModel.isWalkable(gridX, gridY)) {
            // Check if we're dragging from start or goal
            GridModel.Point start = gridModel.getStart();
            GridModel.Point goal = gridModel.getGoal();
            
            if (Math.abs(gridX - start.x) <= 1 && Math.abs(gridY - start.y) <= 1) {
                gridModel.setStart(gridX, gridY);
                repaint();
            } else if (Math.abs(gridX - goal.x) <= 1 && Math.abs(gridY - goal.y) <= 1) {
                gridModel.setGoal(gridX, gridY);
                repaint();
            }
        }
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        if (gridModel == null) {
            return;
        }
        
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        int gridWidth = gridModel.getWidth();
        int gridHeight = gridModel.getHeight();
        
        // Draw grid cells
        for (int y = 0; y < gridHeight; y++) {
            for (int x = 0; x < gridWidth; x++) {
                drawCell(g2d, x, y, gridModel.getCell(x, y));
            }
        }
        
        // Draw frontier cells
        List<GridModel.Point> frontierCells = gridModel.getFrontierCells();
        for (GridModel.Point cell : frontierCells) {
            drawCell(g2d, cell.x, cell.y, GridModel.CellType.FRONTIER);
        }
        
        // Draw visited cells
        List<GridModel.Point> visitedCells = gridModel.getVisitedCells();
        for (GridModel.Point cell : visitedCells) {
            drawCell(g2d, cell.x, cell.y, GridModel.CellType.VISITED);
        }
        
        // Draw path
        List<GridModel.Point> pathCells = gridModel.getPathCells();
        for (GridModel.Point cell : pathCells) {
            drawCell(g2d, cell.x, cell.y, GridModel.CellType.PATH);
        }
        
        // Draw grid lines
        drawGridLines(g2d, gridWidth, gridHeight);
        
        // Draw legend
        drawLegend(g2d);
    }
    
    private void drawCell(Graphics2D g2d, int x, int y, GridModel.CellType cellType) {
        int pixelX = PADDING + x * CELL_SIZE;
        int pixelY = PADDING + y * CELL_SIZE;
        
        Color color = getCellColor(cellType);
        
        // Draw cell with rounded corners for better appearance
        g2d.setColor(color);
        g2d.fillRoundRect(pixelX + 1, pixelY + 1, CELL_SIZE - 2, CELL_SIZE - 2, 4, 4);
        
        // Draw cell border
        g2d.setColor(GRID_COLOR);
        g2d.drawRoundRect(pixelX + 1, pixelY + 1, CELL_SIZE - 2, CELL_SIZE - 2, 4, 4);
        
        // Draw special symbols for start/goal
        if (cellType == GridModel.CellType.START) {
            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("Arial", Font.BOLD, 16));
            FontMetrics fm = g2d.getFontMetrics();
            String text = "S";
            int textX = pixelX + (CELL_SIZE - fm.stringWidth(text)) / 2;
            int textY = pixelY + (CELL_SIZE + fm.getAscent()) / 2;
            g2d.drawString(text, textX, textY);
        } else if (cellType == GridModel.CellType.GOAL) {
            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("Arial", Font.BOLD, 16));
            FontMetrics fm = g2d.getFontMetrics();
            String text = "G";
            int textX = pixelX + (CELL_SIZE - fm.stringWidth(text)) / 2;
            int textY = pixelY + (CELL_SIZE + fm.getAscent()) / 2;
            g2d.drawString(text, textX, textY);
        }
    }
    
    private Color getCellColor(GridModel.CellType cellType) {
        switch (cellType) {
            case EMPTY: return EMPTY_COLOR;
            case WALL: return WALL_COLOR;
            case START: return START_COLOR;
            case GOAL: return GOAL_COLOR;
            case FRONTIER: return FRONTIER_COLOR;
            case VISITED: return VISITED_COLOR;
            case PATH: return PATH_COLOR;
            default: return EMPTY_COLOR;
        }
    }
    
    private void drawGridLines(Graphics2D g2d, int gridWidth, int gridHeight) {
        g2d.setColor(GRID_COLOR);
        
        // Draw vertical lines
        for (int x = 0; x <= gridWidth; x++) {
            int pixelX = PADDING + x * CELL_SIZE;
            g2d.drawLine(pixelX, PADDING, pixelX, PADDING + gridHeight * CELL_SIZE);
        }
        
        // Draw horizontal lines
        for (int y = 0; y <= gridHeight; y++) {
            int pixelY = PADDING + y * CELL_SIZE;
            g2d.drawLine(PADDING, pixelY, PADDING + gridWidth * CELL_SIZE, pixelY);
        }
    }
    
    private void drawLegend(Graphics2D g2d) {
        int legendX = 20;
        int legendY = 20;
        int legendItemHeight = 25;
        int legendWidth = 200;
        
        // Draw legend background
        g2d.setColor(new Color(240, 240, 240));
        g2d.fillRoundRect(legendX - 5, legendY - 5, legendWidth, 220, 10, 10);
        g2d.setColor(Color.GRAY);
        g2d.drawRoundRect(legendX - 5, legendY - 5, legendWidth, 220, 10, 10);
        
        g2d.setFont(new Font("Arial", Font.BOLD, 14));
        g2d.setColor(Color.BLACK);
        g2d.drawString("Legend:", legendX, legendY);
        
        legendY += 25;
        
        // Legend items
        Color[] colors = {EMPTY_COLOR, WALL_COLOR, START_COLOR, GOAL_COLOR, FRONTIER_COLOR, VISITED_COLOR, PATH_COLOR};
        String[] labels = {"Empty", "Wall", "Start", "Goal", "Frontier", "Visited", "Path"};
        
        for (int i = 0; i < colors.length; i++) {
            // Draw colored square
            g2d.setColor(colors[i]);
            g2d.fillRect(legendX, legendY, 18, 18);
            g2d.setColor(Color.BLACK);
            g2d.drawRect(legendX, legendY, 18, 18);
            
            // Draw label
            g2d.setColor(Color.BLACK);
            g2d.setFont(new Font("Arial", Font.PLAIN, 11));
            g2d.drawString(labels[i], legendX + 25, legendY + 13);
            
            legendY += legendItemHeight;
        }
        
        // Instructions section
        legendY += 10;
        g2d.setFont(new Font("Arial", Font.BOLD, 11));
        g2d.setColor(Color.BLACK);
        g2d.drawString("Controls:", legendX, legendY);
        legendY += 20;
        
        g2d.setFont(new Font("Arial", Font.PLAIN, 10));
        g2d.drawString("• Left click: Toggle wall", legendX, legendY);
        legendY += 15;
        g2d.drawString("• Right click: Set start/goal", legendX, legendY);
        legendY += 15;
        g2d.drawString("• Drag to move start/goal", legendX, legendY);
    }
}
