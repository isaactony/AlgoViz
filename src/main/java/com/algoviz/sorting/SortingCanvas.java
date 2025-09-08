package com.algoviz.sorting;

import javax.swing.*;
import java.awt.*;

/**
 * Canvas for visualizing sorting algorithms with colored bars.
 */
public class SortingCanvas extends JPanel {
    private ArrayModel arrayModel;
    private static final int BAR_WIDTH = 20;
    private static final int BAR_SPACING = 2;
    private static final int PADDING = 20;
    
    // Colors for different states
    private static final Color DEFAULT_COLOR = new Color(100, 150, 200);
    private static final Color COMPARED_COLOR = new Color(255, 200, 0);
    private static final Color SWAPPED_COLOR = new Color(255, 100, 100);
    private static final Color HIGHLIGHTED_COLOR = new Color(150, 255, 150);
    private static final Color RANGE_COLOR = new Color(200, 200, 255);
    private static final Color PIVOT_COLOR = new Color(255, 150, 255);
    
    public SortingCanvas() {
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(1000, 600));
    }
    
    public void setArrayModel(ArrayModel arrayModel) {
        this.arrayModel = arrayModel;
        repaint();
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        if (arrayModel == null) {
            return;
        }
        
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        int[] array = arrayModel.getArray();
        int maxValue = getMaxValue(array);
        
        int canvasWidth = getWidth() - 2 * PADDING;
        int canvasHeight = getHeight() - 2 * PADDING;
        
        // Calculate bar dimensions
        int totalBarWidth = array.length * BAR_WIDTH + (array.length - 1) * BAR_SPACING;
        int startX = PADDING + (canvasWidth - totalBarWidth) / 2;
        
        for (int i = 0; i < array.length; i++) {
            int barHeight = (int) ((double) array[i] / maxValue * canvasHeight);
            int x = startX + i * (BAR_WIDTH + BAR_SPACING);
            int y = PADDING + canvasHeight - barHeight;
            
            // Determine bar color based on state
            Color barColor = getBarColor(i);
            
            // Draw bar
            g2d.setColor(barColor);
            g2d.fillRect(x, y, BAR_WIDTH, barHeight);
            
            // Draw bar outline
            g2d.setColor(Color.BLACK);
            g2d.drawRect(x, y, BAR_WIDTH, barHeight);
            
            // Draw value text
            if (BAR_WIDTH > 15) {
                g2d.setColor(Color.BLACK);
                g2d.setFont(new Font("Arial", Font.PLAIN, 10));
                String value = String.valueOf(array[i]);
                FontMetrics fm = g2d.getFontMetrics();
                int textWidth = fm.stringWidth(value);
                int textX = x + (BAR_WIDTH - textWidth) / 2;
                int textY = y - 5;
                g2d.drawString(value, textX, textY);
            }
        }
        
        // Draw legend
        drawLegend(g2d);
    }
    
    private Color getBarColor(int index) {
        if (arrayModel == null) {
            return DEFAULT_COLOR;
        }
        
        // Check different states in order of priority
        if (index == arrayModel.getPivotIndex()) {
            return PIVOT_COLOR;
        }
        
        if (contains(arrayModel.getSwappedIndices(), index)) {
            return SWAPPED_COLOR;
        }
        
        if (contains(arrayModel.getComparedIndices(), index)) {
            return COMPARED_COLOR;
        }
        
        if (contains(arrayModel.getHighlightedIndices(), index)) {
            return HIGHLIGHTED_COLOR;
        }
        
        if (contains(arrayModel.getRangeIndices(), index)) {
            return RANGE_COLOR;
        }
        
        return DEFAULT_COLOR;
    }
    
    private boolean contains(int[] array, int value) {
        for (int item : array) {
            if (item == value) {
                return true;
            }
        }
        return false;
    }
    
    private int getMaxValue(int[] array) {
        int max = array[0];
        for (int value : array) {
            if (value > max) {
                max = value;
            }
        }
        return max;
    }
    
    private void drawLegend(Graphics2D g2d) {
        int legendX = 10;
        int legendY = 10;
        int legendItemHeight = 20;
        
        g2d.setFont(new Font("Arial", Font.BOLD, 12));
        g2d.setColor(Color.BLACK);
        g2d.drawString("Legend:", legendX, legendY);
        
        legendY += legendItemHeight;
        
        // Legend items
        Color[] colors = {DEFAULT_COLOR, COMPARED_COLOR, SWAPPED_COLOR, HIGHLIGHTED_COLOR, RANGE_COLOR, PIVOT_COLOR};
        String[] labels = {"Normal", "Compared", "Swapped", "Highlighted", "Range", "Pivot"};
        
        for (int i = 0; i < colors.length; i++) {
            g2d.setColor(colors[i]);
            g2d.fillRect(legendX, legendY, 15, 15);
            g2d.setColor(Color.BLACK);
            g2d.drawRect(legendX, legendY, 15, 15);
            
            g2d.setColor(Color.BLACK);
            g2d.setFont(new Font("Arial", Font.PLAIN, 10));
            g2d.drawString(labels[i], legendX + 20, legendY + 12);
            
            legendY += legendItemHeight;
        }
    }
}
