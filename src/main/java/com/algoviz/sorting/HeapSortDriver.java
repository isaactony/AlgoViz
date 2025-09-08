package com.algoviz.sorting;

import com.algoviz.core.Tickable;

/**
 * Heap Sort algorithm implementation with step-by-step visualization.
 */
public class HeapSortDriver implements Tickable {
    private final ArrayModel arrayModel;
    private int heapSize;
    private int i = 0;
    private boolean isBuildingHeap = true;
    private boolean isRunning = false;
    private boolean isCompleted = false;
    
    public HeapSortDriver(ArrayModel arrayModel) {
        this.arrayModel = arrayModel;
        heapSize = arrayModel.length();
    }
    
    @Override
    public boolean tick() {
        if (isCompleted) {
            return false;
        }
        
        isRunning = true;
        
        if (isBuildingHeap) {
            // Build max heap
            if (i >= 0) {
                heapify(i);
                i--;
                arrayModel.nextStep();
                return true;
            } else {
                // Heap building completed, start extraction
                isBuildingHeap = false;
                i = heapSize - 1;
                return true;
            }
        } else {
            // Extract elements from heap
            if (i > 0) {
                // Move current root to end
                arrayModel.swap(0, i);
                arrayModel.highlight(0, i);
                
                // Reduce heap size and heapify root
                heapSize--;
                heapify(0);
                
                arrayModel.nextStep();
                i--;
                return true;
            } else {
                // Sorting completed
                isCompleted = true;
                isRunning = false;
                arrayModel.clearHighlights();
                return false;
            }
        }
    }
    
    private void heapify(int root) {
        int largest = root;
        int left = 2 * root + 1;
        int right = 2 * root + 2;
        
        // Compare with left child
        if (left < heapSize) {
            arrayModel.compare(left, largest);
            if (arrayModel.get(left) > arrayModel.get(largest)) {
                largest = left;
            }
        }
        
        // Compare with right child
        if (right < heapSize) {
            arrayModel.compare(right, largest);
            if (arrayModel.get(right) > arrayModel.get(largest)) {
                largest = right;
            }
        }
        
        // If largest is not root
        if (largest != root) {
            arrayModel.swap(root, largest);
            arrayModel.highlight(root, largest);
            
            // Recursively heapify the affected sub-tree
            heapify(largest);
        }
    }
    
    @Override
    public void reset() {
        heapSize = arrayModel.length();
        i = heapSize / 2 - 1; // Start from last non-leaf node
        isBuildingHeap = true;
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
        // O(n log n) operations
        return arrayModel.length() * (int) Math.ceil(Math.log(arrayModel.length()) / Math.log(2));
    }
}
