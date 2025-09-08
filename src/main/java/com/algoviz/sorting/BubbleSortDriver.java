package com.algoviz.sorting;

import com.algoviz.core.Tickable;

/**
 * Bubble Sort algorithm implementation with step-by-step visualization.
 */
public class BubbleSortDriver implements Tickable {
    private final ArrayModel arrayModel;
    private int i = 0;
    private int j = 0;
    private boolean swapped = false;
    private boolean isRunning = false;
    private boolean isCompleted = false;
    
    public BubbleSortDriver(ArrayModel arrayModel) {
        this.arrayModel = arrayModel;
    }
    
    @Override
    public boolean tick() {
        if (isCompleted) {
            return false;
        }
        
        isRunning = true;
        
        // Outer loop: number of passes
        if (i < arrayModel.length() - 1) {
            // Inner loop: compare adjacent elements
            if (j < arrayModel.length() - 1 - i) {
                // Compare elements
                arrayModel.compare(j, j + 1);
                arrayModel.nextStep();
                
                // Swap if needed
                if (arrayModel.get(j) > arrayModel.get(j + 1)) {
                    arrayModel.swap(j, j + 1);
                    swapped = true;
                }
                
                j++;
                return true;
            } else {
                // End of inner loop
                if (!swapped) {
                    // No swaps occurred, array is sorted
                    isCompleted = true;
                    isRunning = false;
                    arrayModel.clearHighlights();
                    return false;
                }
                
                swapped = false;
                i++;
                j = 0;
                return true;
            }
        } else {
            // Sorting completed
            isCompleted = true;
            isRunning = false;
            arrayModel.clearHighlights();
            return false;
        }
    }
    
    @Override
    public void reset() {
        i = 0;
        j = 0;
        swapped = false;
        isRunning = false;
        isCompleted = false;
        arrayModel.reset();
    }
    
    @Override
    public boolean isRunning() {
        return isRunning;
    }
    
    @Override
    public int getCurrentStep() {
        return arrayModel.getCurrentStep();
    }
    
    @Override
    public int getTotalSteps() {
        // Worst case: O(n²) comparisons
        return arrayModel.length() * (arrayModel.length() - 1) / 2;
    }
}
