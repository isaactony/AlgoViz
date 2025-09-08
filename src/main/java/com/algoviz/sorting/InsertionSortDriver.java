package com.algoviz.sorting;

import com.algoviz.core.Tickable;

/**
 * Insertion Sort algorithm implementation with step-by-step visualization.
 */
public class InsertionSortDriver implements Tickable {
    private final ArrayModel arrayModel;
    private int i = 1; // Start from second element
    private int j = 0;
    private int key = 0;
    private boolean isRunning = false;
    private boolean isCompleted = false;
    private boolean isShifting = false;
    
    public InsertionSortDriver(ArrayModel arrayModel) {
        this.arrayModel = arrayModel;
    }
    
    @Override
    public boolean tick() {
        if (isCompleted) {
            return false;
        }
        
        isRunning = true;
        
        if (i < arrayModel.length()) {
            if (!isShifting) {
                // Store current element as key
                key = arrayModel.get(i);
                arrayModel.highlight(i);
                arrayModel.nextStep();
                isShifting = true;
                j = i - 1;
                return true;
            } else {
                // Shift elements greater than key
                if (j >= 0 && arrayModel.get(j) > key) {
                    arrayModel.compare(j, i); // Visual comparison
                    arrayModel.set(j + 1, arrayModel.get(j));
                    arrayModel.highlight(j, j + 1);
                    arrayModel.nextStep();
                    j--;
                    return true;
                } else {
                    // Insert key at correct position
                    arrayModel.set(j + 1, key);
                    arrayModel.highlight(j + 1);
                    arrayModel.nextStep();
                    arrayModel.clearHighlights();
                    i++;
                    isShifting = false;
                    return true;
                }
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
        i = 1;
        j = 0;
        key = 0;
        isRunning = false;
        isCompleted = false;
        isShifting = false;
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
        // Worst case: O(n²) operations
        return arrayModel.length() * (arrayModel.length() - 1) / 2;
    }
}
