package com.algoviz.sorting;

import com.algoviz.core.AnimationClock;
import com.algoviz.core.Tickable;
import com.algoviz.ui.BasePanel;
import javax.swing.*;
import java.awt.*;

/**
 * Panel for sorting algorithm visualization.
 */
public class SortingPanel extends BasePanel {
    private ArrayModel arrayModel;
    private SortingCanvas canvas;
    private Tickable currentAlgorithm;
    
    public SortingPanel(AnimationClock animationClock) {
        super(animationClock);
        initializeArray();
    }
    
    private void initializeArray() {
        int size = sizeSlider.getValue();
        arrayModel = new ArrayModel(size);
        canvas.setArrayModel(arrayModel);
    }
    
    @Override
    protected void populateAlgorithmSelector() {
        algorithmSelector.addItem("Bubble Sort");
        algorithmSelector.addItem("Insertion Sort");
        algorithmSelector.addItem("Selection Sort");
        algorithmSelector.addItem("Merge Sort");
        algorithmSelector.addItem("Quick Sort");
        algorithmSelector.addItem("Heap Sort");
    }
    
    @Override
    protected JPanel createCanvasPanel() {
        canvas = new SortingCanvas();
        return canvas;
    }
    
    @Override
    protected void onAlgorithmChanged() {
        String selectedAlgorithm = (String) algorithmSelector.getSelectedItem();
        
        switch (selectedAlgorithm) {
            case "Bubble Sort":
                currentAlgorithm = new BubbleSortDriver(arrayModel);
                break;
            case "Insertion Sort":
                currentAlgorithm = new InsertionSortDriver(arrayModel);
                break;
            case "Selection Sort":
                currentAlgorithm = new SelectionSortDriver(arrayModel);
                break;
            case "Merge Sort":
                currentAlgorithm = new MergeSortDriver(arrayModel);
                break;
            case "Quick Sort":
                currentAlgorithm = new QuickSortDriver(arrayModel);
                break;
            case "Heap Sort":
                currentAlgorithm = new HeapSortDriver(arrayModel);
                break;
        }
        
        animationClock.setAlgorithm(currentAlgorithm);
    }
    
    @Override
    protected void onSizeChanged(int newSize) {
        arrayModel = new ArrayModel(newSize);
        canvas.setArrayModel(arrayModel);
        
        // Create new algorithm instance with new array
        onAlgorithmChanged();
    }
    
    @Override
    protected void onShuffle() {
        arrayModel.shuffle();
        canvas.repaint();
        updateMetrics();
    }
    
    @Override
    protected void onReset() {
        arrayModel.reset();
        canvas.repaint();
        updateMetrics();
    }
    
    @Override
    protected void updateMetrics() {
        String metrics = String.format(
            "Steps: %d | Comparisons: %d | Swaps: %d | Sorted: %s",
            arrayModel.getCurrentStep(),
            arrayModel.getComparisons(),
            arrayModel.getSwaps(),
            arrayModel.isSorted() ? "Yes" : "No"
        );
        metricsLabel.setText(metrics);
    }
    
    @Override
    protected int getMinSize() { return 5; }
    
    @Override
    protected int getMaxSize() { return 100; }
    
    @Override
    protected int getDefaultSize() { return 20; }
    
    @Override
    protected int getSizeTickSpacing() { return 10; }
}
