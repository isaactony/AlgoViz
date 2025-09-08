package com.algoviz.sorting;

import com.algoviz.core.Tickable;
import java.util.ArrayList;
import java.util.List;

/**
 * Quick Sort algorithm implementation with step-by-step visualization.
 */
public class QuickSortDriver implements Tickable {
    private final ArrayModel arrayModel;
    private List<QuickStep> steps;
    private int currentStepIndex = 0;
    private boolean isRunning = false;
    private boolean isCompleted = false;
    
    public QuickSortDriver(ArrayModel arrayModel) {
        this.arrayModel = arrayModel;
        generateSteps();
    }
    
    private void generateSteps() {
        steps = new ArrayList<>();
        int[] array = arrayModel.getArray();
        quickSortSteps(array, 0, array.length - 1, 0);
    }
    
    private void quickSortSteps(int[] array, int low, int high, int depth) {
        if (low < high) {
            // Partition the array
            int pivotIndex = partitionSteps(array, low, high, depth);
            
            // Recursively sort elements before and after partition
            quickSortSteps(array, low, pivotIndex - 1, depth + 1);
            quickSortSteps(array, pivotIndex + 1, high, depth + 1);
        }
    }
    
    private int partitionSteps(int[] array, int low, int high, int depth) {
        int pivot = array[high];
        steps.add(new QuickStep(QuickStepType.SET_PIVOT, high, pivot, depth));
        
        int i = low - 1;
        
        for (int j = low; j < high; j++) {
            steps.add(new QuickStep(QuickStepType.COMPARE, j, high, depth));
            
            if (array[j] < pivot) {
                i++;
                if (i != j) {
                    steps.add(new QuickStep(QuickStepType.SWAP, i, j, depth));
                    swap(array, i, j);
                }
            }
        }
        
        steps.add(new QuickStep(QuickStepType.SWAP, i + 1, high, depth));
        swap(array, i + 1, high);
        
        return i + 1;
    }
    
    private void swap(int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
    
    @Override
    public boolean tick() {
        if (isCompleted || currentStepIndex >= steps.size()) {
            return false;
        }
        
        isRunning = true;
        QuickStep step = steps.get(currentStepIndex);
        
        switch (step.type) {
            case SET_PIVOT:
                arrayModel.setPivot(step.left);
                arrayModel.highlight(step.left);
                break;
            case COMPARE:
                arrayModel.compare(step.left, step.right);
                arrayModel.highlight(step.left, step.right);
                break;
            case SWAP:
                arrayModel.swap(step.left, step.right);
                arrayModel.highlight(step.left, step.right);
                break;
        }
        
        arrayModel.nextStep();
        currentStepIndex++;
        
        if (currentStepIndex >= steps.size()) {
            isCompleted = true;
            isRunning = false;
            arrayModel.clearHighlights();
            return false;
        }
        
        return true;
    }
    
    @Override
    public void reset() {
        currentStepIndex = 0;
        isRunning = false;
        isCompleted = false;
        arrayModel.reset();
        generateSteps();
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
        return steps.size();
    }
    
    private static class QuickStep {
        QuickStepType type;
        int left, right, value, depth;
        
        QuickStep(QuickStepType type, int left, int right, int depth) {
            this.type = type;
            this.left = left;
            this.right = right;
            this.depth = depth;
        }
        
        QuickStep(QuickStepType type, int left, int value, int depth, boolean isValue) {
            this.type = type;
            this.left = left;
            this.value = value;
            this.depth = depth;
        }
    }
    
    private enum QuickStepType {
        SET_PIVOT, COMPARE, SWAP
    }
}
