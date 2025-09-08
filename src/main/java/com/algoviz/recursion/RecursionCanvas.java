package com.algoviz.recursion;

import javax.swing.*;
import java.awt.*;
import java.util.Stack;

/**
 * Canvas for visualizing Tower of Hanoi puzzle.
 */
public class RecursionCanvas extends JPanel {
    private HanoiModel hanoiModel;
    private static final int TOWER_WIDTH = 20;
    private static final int DISK_HEIGHT = 30;
    private static final int BASE_HEIGHT = 20;
    private static final int PADDING = 50;
    
    // Colors
    private static final Color TOWER_COLOR = new Color(139, 69, 19); // Brown
    private static final Color BASE_COLOR = new Color(160, 82, 45); // Saddle brown
    private static final Color BACKGROUND_COLOR = new Color(245, 245, 220); // Beige
    
    public RecursionCanvas() {
        setBackground(BACKGROUND_COLOR);
        setPreferredSize(new Dimension(800, 600));
    }
    
    public void setHanoiModel(HanoiModel hanoiModel) {
        this.hanoiModel = hanoiModel;
        repaint();
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        if (hanoiModel == null) {
            return;
        }
        
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        int canvasWidth = getWidth();
        int canvasHeight = getHeight();
        int towerSpacing = canvasWidth / 4;
        int towerBaseY = canvasHeight - PADDING - BASE_HEIGHT;
        int towerTopY = towerBaseY - (hanoiModel.getDiskCount() + 1) * DISK_HEIGHT;
        
        // Draw bases
        for (int i = 0; i < 3; i++) {
            int towerX = PADDING + (i + 1) * towerSpacing - TOWER_WIDTH / 2;
            drawTowerBase(g2d, towerX, towerBaseY);
        }
        
        // Draw towers
        for (int i = 0; i < 3; i++) {
            int towerX = PADDING + (i + 1) * towerSpacing;
            drawTower(g2d, towerX, towerTopY, towerBaseY);
        }
        
        // Draw disks
        java.util.List<Stack<Integer>> towers = hanoiModel.getTowers();
        for (int towerIndex = 0; towerIndex < 3; towerIndex++) {
            Stack<Integer> tower = towers.get(towerIndex);
            int towerX = PADDING + (towerIndex + 1) * towerSpacing;
            
            for (int diskIndex = 0; diskIndex < tower.size(); diskIndex++) {
                int disk = tower.get(diskIndex);
                int diskY = towerBaseY - (diskIndex + 1) * DISK_HEIGHT;
                
                // Check if this disk is currently being moved
                if (disk == hanoiModel.getMovingDisk() && towerIndex == hanoiModel.getFromTower()) {
                    drawMovingDisk(g2d, disk, towerX, diskY);
                } else {
                    drawDisk(g2d, disk, towerX, diskY);
                }
            }
        }
        
        // Draw moving disk if in transit
        if (hanoiModel.getMovingDisk() != -1 && hanoiModel.getAnimationPhase() == 1) {
            int movingDisk = hanoiModel.getMovingDisk();
            int fromTowerX = PADDING + (hanoiModel.getFromTower() + 1) * towerSpacing;
            int toTowerX = PADDING + (hanoiModel.getToTower() + 1) * towerSpacing;
            int movingY = towerBaseY - (hanoiModel.getDiskCount() + 2) * DISK_HEIGHT;
            
            // Interpolate position
            int currentX = fromTowerX + (toTowerX - fromTowerX) / 2;
            drawMovingDisk(g2d, movingDisk, currentX, movingY);
        }
        
        // Draw labels
        drawLabels(g2d, towerSpacing, towerBaseY);
        
        // Draw legend
        drawLegend(g2d);
    }
    
    private void drawTowerBase(Graphics2D g2d, int x, int y) {
        g2d.setColor(BASE_COLOR);
        g2d.fillRect(x, y, TOWER_WIDTH, BASE_HEIGHT);
        g2d.setColor(Color.BLACK);
        g2d.drawRect(x, y, TOWER_WIDTH, BASE_HEIGHT);
    }
    
    private void drawTower(Graphics2D g2d, int x, int topY, int bottomY) {
        g2d.setColor(TOWER_COLOR);
        g2d.fillRect(x - TOWER_WIDTH / 2, topY, TOWER_WIDTH, bottomY - topY);
        g2d.setColor(Color.BLACK);
        g2d.drawRect(x - TOWER_WIDTH / 2, topY, TOWER_WIDTH, bottomY - topY);
    }
    
    private void drawDisk(Graphics2D g2d, int diskSize, int centerX, int y) {
        int diskWidth = diskSize * 15 + 20; // Proportional width
        int x = centerX - diskWidth / 2;
        
        // Color based on disk size
        Color diskColor = getDiskColor(diskSize);
        g2d.setColor(diskColor);
        g2d.fillRect(x, y, diskWidth, DISK_HEIGHT);
        
        // Draw disk outline
        g2d.setColor(Color.BLACK);
        g2d.drawRect(x, y, diskWidth, DISK_HEIGHT);
        
        // Draw disk number
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 12));
        FontMetrics fm = g2d.getFontMetrics();
        String text = String.valueOf(diskSize);
        int textX = centerX - fm.stringWidth(text) / 2;
        int textY = y + DISK_HEIGHT / 2 + fm.getAscent() / 2;
        g2d.drawString(text, textX, textY);
    }
    
    private void drawMovingDisk(Graphics2D g2d, int diskSize, int centerX, int y) {
        int diskWidth = diskSize * 15 + 20;
        int x = centerX - diskWidth / 2;
        
        // Highlight moving disk
        Color diskColor = getDiskColor(diskSize).brighter();
        g2d.setColor(diskColor);
        g2d.fillRect(x, y, diskWidth, DISK_HEIGHT);
        
        // Draw thick outline for moving disk
        g2d.setColor(Color.RED);
        g2d.setStroke(new BasicStroke(3));
        g2d.drawRect(x, y, diskWidth, DISK_HEIGHT);
        g2d.setStroke(new BasicStroke(1));
        
        // Draw disk number
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 12));
        FontMetrics fm = g2d.getFontMetrics();
        String text = String.valueOf(diskSize);
        int textX = centerX - fm.stringWidth(text) / 2;
        int textY = y + DISK_HEIGHT / 2 + fm.getAscent() / 2;
        g2d.drawString(text, textX, textY);
    }
    
    private Color getDiskColor(int diskSize) {
        // Generate colors based on disk size
        float hue = (float) diskSize / hanoiModel.getDiskCount();
        return Color.getHSBColor(hue, 0.7f, 0.8f);
    }
    
    private void drawLabels(Graphics2D g2d, int towerSpacing, int baseY) {
        g2d.setColor(Color.BLACK);
        g2d.setFont(new Font("Arial", Font.BOLD, 16));
        
        String[] labels = {"A", "B", "C"};
        for (int i = 0; i < 3; i++) {
            int towerX = PADDING + (i + 1) * towerSpacing;
            FontMetrics fm = g2d.getFontMetrics();
            int textX = towerX - fm.stringWidth(labels[i]) / 2;
            int textY = baseY + BASE_HEIGHT + 25;
            g2d.drawString(labels[i], textX, textY);
        }
    }
    
    private void drawLegend(Graphics2D g2d) {
        int legendX = 10;
        int legendY = 10;
        
        g2d.setFont(new Font("Arial", Font.BOLD, 12));
        g2d.setColor(Color.BLACK);
        g2d.drawString("Tower of Hanoi", legendX, legendY);
        
        legendY += 20;
        g2d.setFont(new Font("Arial", Font.PLAIN, 10));
        g2d.drawString("Move all disks from tower A to tower C", legendX, legendY);
        legendY += 15;
        g2d.drawString("Larger disks cannot be placed on smaller ones", legendX, legendY);
        legendY += 15;
        g2d.drawString("Optimal solution: 2^n - 1 moves", legendX, legendY);
    }
}
