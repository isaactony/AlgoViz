package com.algoviz.pathfinding;

import com.algoviz.core.AnimationClock;
import com.algoviz.core.Tickable;
import com.algoviz.ui.BasePanel;
import javax.swing.*;
import java.awt.*;

/**
 * Panel for pathfinding algorithm visualization.
 */
public class PathfindingPanel extends BasePanel {
    private GridModel gridModel;
    private PathfindingCanvas canvas;
    private Tickable currentAlgorithm;
    private JComboBox<String> heuristicSelector;
    
    public PathfindingPanel(AnimationClock animationClock) {
        super(animationClock);
        initializeGrid();
        setupAdditionalControls();
    }
    
    private void initializeGrid() {
        int size = sizeSlider.getValue();
        gridModel = new GridModel(size, size);
        canvas.setGridModel(gridModel);
    }
    
    private void setupAdditionalControls() {
        // Add heuristic selector for A* algorithm
        controlPanel.add(new JLabel("Heuristic:"));
        heuristicSelector = new JComboBox<>();
        heuristicSelector.addItem("Manhattan");
        heuristicSelector.addItem("Euclidean");
        controlPanel.add(heuristicSelector);
        
        // Add wall generation button
        JButton generateWallsButton = new JButton("Generate Walls");
        generateWallsButton.addActionListener(e -> generateRandomWalls());
        controlPanel.add(generateWallsButton);
        
        // Add clear walls button
        JButton clearWallsButton = new JButton("Clear Walls");
        clearWallsButton.addActionListener(e -> clearWalls());
        controlPanel.add(clearWallsButton);
    }
    
    @Override
    protected void populateAlgorithmSelector() {
        algorithmSelector.addItem("Dijkstra");
        algorithmSelector.addItem("A* Search");
    }
    
    @Override
    protected JPanel createCanvasPanel() {
        canvas = new PathfindingCanvas();
        return canvas;
    }
    
    @Override
    protected void onAlgorithmChanged() {
        String selectedAlgorithm = (String) algorithmSelector.getSelectedItem();
        String selectedHeuristic = (String) heuristicSelector.getSelectedItem();
        
        switch (selectedAlgorithm) {
            case "Dijkstra":
                currentAlgorithm = new DijkstraDriver(gridModel);
                break;
            case "A* Search":
                Heuristic heuristic = selectedHeuristic.equals("Manhattan") ? 
                    new ManhattanHeuristic() : new EuclideanHeuristic();
                currentAlgorithm = new AStarDriver(gridModel, heuristic);
                break;
        }
        
        animationClock.setAlgorithm(currentAlgorithm);
    }
    
    @Override
    protected void onSizeChanged(int newSize) {
        gridModel = new GridModel(newSize, newSize);
        canvas.setGridModel(gridModel);
        
        // Create new algorithm instance with new grid
        onAlgorithmChanged();
    }
    
    @Override
    protected void onShuffle() {
        generateRandomWalls();
    }
    
    @Override
    protected void onReset() {
        gridModel.reset();
        canvas.repaint();
        updateMetrics();
    }
    
    private void generateRandomWalls() {
        gridModel.generateRandomWalls(0.3); // 30% wall probability
        canvas.repaint();
        updateMetrics();
    }
    
    private void clearWalls() {
        gridModel.reset();
        canvas.repaint();
        updateMetrics();
    }
    
    @Override
    protected void updateMetrics() {
        String algorithm = (String) algorithmSelector.getSelectedItem();
        String heuristic = algorithm.equals("A* Search") ? 
            " (" + heuristicSelector.getSelectedItem() + ")" : "";
        
        String metrics = String.format(
            "Algorithm: %s%s | Steps: %d | Nodes Explored: %d | Path Length: %d",
            algorithm, heuristic,
            gridModel.getCurrentStep(),
            gridModel.getNodesExplored(),
            gridModel.getPathLength()
        );
        metricsLabel.setText(metrics);
    }
    
    @Override
    protected int getMinSize() { return 5; }
    
    @Override
    protected int getMaxSize() { return 50; }
    
    @Override
    protected int getDefaultSize() { return 15; }
    
    @Override
    protected int getSizeTickSpacing() { return 5; }
}
