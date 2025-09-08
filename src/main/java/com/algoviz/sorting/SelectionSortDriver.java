package com.algoviz.sorting;

import com.algoviz.core.Tickable;

/**
 * Selection Sort algorithm implementation with step-by-step visualization.
 */
public class SelectionSortDriver implements Tickable {
    private final ArrayModel arrayModel;
    private int i = 0; // Current position
    private int j = 0; // Search index
    private int minIndex = 0; // Index of minimum element
    private boolean isRunning = false;
    private boolean isCompleted = false;
    private boolean isSearching = false;
    
    public SelectionSortDriver(ArrayModel arrayModel) {
        this.arrayModel = arrayModel;
    }
    
    @Override
    public boolean tick() {
        if (isCompleted) {
            return false;
        }
        
        isRunning = true;
        
        if (i < arrayModel.length() - 1) {
            if (!isSearching) {
                // Start searching for minimum element
                minIndex = i;
                j = i + 1;
                isSearching = true;
                arrayModel.highlight(i, minIndex);
                arrayModel.nextStep();
                return true;
            } else {
                // Continue searching
                if (j < arrayModel.length()) {
                    arrayModel.compare(j, minIndex);
                    arrayModel.highlight(i, j, minIndex);
                    arrayModel.nextStep();
                    
                    if (arrayModel.get(j) < arrayModel.get(minIndex)) {
                        minIndex = j;
                    }
                    
                    j++;
                    return true;
                } else {
                    // Found minimum, swap if necessary
                    if (minIndex != i) {
                        arrayModel.swap(i, minIndex);
                        arrayModel.highlight(i, minIndex);
                    }
                    arrayModel.nextStep();
                    arrayModel.clearHighlights();
                    
                    i++;
                    isSearching = false;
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
        i = 0;
        j = 0;
        minIndex = 0;
        isRunning = false;
        isCompleted = false;
        isSearching = false;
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
        // Always O(n²) comparisons
        return arrayModel.length() * (arrayModel.length() - 1) / 2;
    }
}
