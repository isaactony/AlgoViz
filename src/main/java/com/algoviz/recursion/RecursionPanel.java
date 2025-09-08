package com.algoviz.recursion;

import com.algoviz.core.AnimationClock;
import com.algoviz.core.Tickable;
import com.algoviz.ui.BasePanel;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Panel for recursion algorithm visualization (Tower of Hanoi).
 */
public class RecursionPanel extends BasePanel {
    private HanoiModel hanoiModel;
    private RecursionCanvas canvas;
    private Tickable currentAlgorithm;
    
    public RecursionPanel(AnimationClock animationClock) {
        super(animationClock);
        initializeHanoi();
    }
    
    private void initializeHanoi() {
        int size = sizeSlider.getValue();
        hanoiModel = new HanoiModel(size);
        canvas.setHanoiModel(hanoiModel);
    }
    
    @Override
    protected void populateAlgorithmSelector() {
        algorithmSelector.addItem("Tower of Hanoi");
    }
    
    @Override
    protected JPanel createCanvasPanel() {
        canvas = new RecursionCanvas();
        return canvas;
    }
    
    @Override
    protected void onAlgorithmChanged() {
        String selectedAlgorithm = (String) algorithmSelector.getSelectedItem();
        
        switch (selectedAlgorithm) {
            case "Tower of Hanoi":
                currentAlgorithm = new HanoiDriver(hanoiModel);
                break;
        }
        
        animationClock.setAlgorithm(currentAlgorithm);
    }
    
    @Override
    protected void onSizeChanged(int newSize) {
        hanoiModel = new HanoiModel(newSize);
        canvas.setHanoiModel(hanoiModel);
        
        // Create new algorithm instance with new model
        onAlgorithmChanged();
    }
    
    @Override
    protected void onShuffle() {
        // For Hanoi, "shuffle" means reset to initial state
        hanoiModel.reset();
        canvas.repaint();
        updateMetrics();
    }
    
    @Override
    protected void onReset() {
        hanoiModel.reset();
        canvas.repaint();
        updateMetrics();
    }
    
    @Override
    protected void updateMetrics() {
        String metrics = String.format(
            "Moves: %d/%d | Steps: %d | Completed: %s",
            hanoiModel.getMoveCount(),
            hanoiModel.getOptimalMoveCount(),
            hanoiModel.getCurrentStep(),
            hanoiModel.isCompleted() ? "Yes" : "No"
        );
        metricsLabel.setText(metrics);
    }
    
    @Override
    protected int getMinSize() { return 3; }
    
    @Override
    protected int getMaxSize() { return 8; }
    
    @Override
    protected int getDefaultSize() { return 4; }
    
    @Override
    protected int getSizeTickSpacing() { return 1; }
}
