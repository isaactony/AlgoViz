package com.algoviz.sorting;

import com.algoviz.core.Tickable;
import java.util.ArrayList;
import java.util.List;

/**
 * Merge Sort algorithm implementation with step-by-step visualization.
 */
public class MergeSortDriver implements Tickable {
    private final ArrayModel arrayModel;
    private List<MergeStep> steps;
    private int currentStepIndex = 0;
    private boolean isRunning = false;
    private boolean isCompleted = false;
    
    public MergeSortDriver(ArrayModel arrayModel) {
        this.arrayModel = arrayModel;
        generateSteps();
    }
    
    private void generateSteps() {
        steps = new ArrayList<>();
        int[] array = arrayModel.getArray();
        mergeSortSteps(array, 0, array.length - 1, 0);
    }
    
    private void mergeSortSteps(int[] array, int left, int right, int depth) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            
            // Add step for highlighting current range
            steps.add(new MergeStep(MergeStepType.HIGHLIGHT_RANGE, left, right, depth));
            
            // Recursively sort left and right halves
            mergeSortSteps(array, left, mid, depth + 1);
            mergeSortSteps(array, mid + 1, right, depth + 1);
            
            // Merge the sorted halves
            mergeSteps(array, left, mid, right, depth);
        }
    }
    
    private void mergeSteps(int[] array, int left, int mid, int right, int depth) {
        int[] leftArray = new int[mid - left + 1];
        int[] rightArray = new int[right - mid];
        
        // Copy data to temp arrays
        for (int i = 0; i < leftArray.length; i++) {
            leftArray[i] = array[left + i];
        }
        for (int j = 0; j < rightArray.length; j++) {
            rightArray[j] = array[mid + 1 + j];
        }
        
        // Merge the temp arrays back
        int i = 0, j = 0, k = left;
        
        while (i < leftArray.length && j < rightArray.length) {
            steps.add(new MergeStep(MergeStepType.COMPARE, left + i, mid + 1 + j, depth));
            
            if (leftArray[i] <= rightArray[j]) {
                steps.add(new MergeStep(MergeStepType.ASSIGN, k, leftArray[i], depth, true));
                array[k] = leftArray[i];
                i++;
            } else {
                steps.add(new MergeStep(MergeStepType.ASSIGN, k, rightArray[j], depth, true));
                array[k] = rightArray[j];
                j++;
            }
            k++;
        }
        
        // Copy remaining elements
        while (i < leftArray.length) {
            steps.add(new MergeStep(MergeStepType.ASSIGN, k, leftArray[i], depth, true));
            array[k] = leftArray[i];
            i++;
            k++;
        }
        
        while (j < rightArray.length) {
            steps.add(new MergeStep(MergeStepType.ASSIGN, k, rightArray[j], depth, true));
            array[k] = rightArray[j];
            j++;
            k++;
        }
    }
    
    @Override
    public boolean tick() {
        if (isCompleted || currentStepIndex >= steps.size()) {
            return false;
        }
        
        isRunning = true;
        MergeStep step = steps.get(currentStepIndex);
        
        switch (step.type) {
            case HIGHLIGHT_RANGE:
                arrayModel.highlightRange(step.left, step.right);
                break;
            case COMPARE:
                arrayModel.compare(step.left, step.right);
                break;
            case ASSIGN:
                arrayModel.set(step.left, step.value);
                arrayModel.highlight(step.left);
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
    
    private static class MergeStep {
        MergeStepType type;
        int left, right, value, depth;
        
        MergeStep(MergeStepType type, int left, int right, int depth) {
            this.type = type;
            this.left = left;
            this.right = right;
            this.depth = depth;
        }
        
        MergeStep(MergeStepType type, int left, int value, int depth, boolean isValue) {
            this.type = type;
            this.left = left;
            this.value = value;
            this.depth = depth;
        }
    }
    
    private enum MergeStepType {
        HIGHLIGHT_RANGE, COMPARE, ASSIGN
    }
}
