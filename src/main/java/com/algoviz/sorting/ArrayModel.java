package com.algoviz.sorting;

import java.util.Arrays;
import java.util.Random;

/**
 * Model representing an array of integers for sorting visualization.
 * Tracks the current state and provides methods for algorithm operations.
 */
public class ArrayModel {
    private int[] array;
    private int[] originalArray;
    private int comparisons = 0;
    private int swaps = 0;
    private int currentStep = 0;
    
    // State tracking for visualization
    private int[] highlightedIndices = new int[0];
    private int[] comparedIndices = new int[0];
    private int[] swappedIndices = new int[0];
    private int[] rangeIndices = new int[0];
    private int pivotIndex = -1;
    
    public ArrayModel(int size) {
        this.array = new int[size];
        this.originalArray = new int[size];
        generateRandomArray();
    }
    
    public ArrayModel(int[] array) {
        this.array = Arrays.copyOf(array, array.length);
        this.originalArray = Arrays.copyOf(array, array.length);
    }
    
    private void generateRandomArray() {
        Random random = new Random();
        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(100) + 1; // Values from 1 to 100
        }
        System.arraycopy(array, 0, originalArray, 0, array.length);
    }
    
    public void shuffle() {
        Random random = new Random();
        for (int i = array.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            swap(i, j);
        }
        resetCounters();
    }
    
    public void reset() {
        System.arraycopy(originalArray, 0, array, 0, array.length);
        resetCounters();
        clearHighlights();
    }
    
    private void resetCounters() {
        comparisons = 0;
        swaps = 0;
        currentStep = 0;
    }
    
    public void clearHighlights() {
        highlightedIndices = new int[0];
        comparedIndices = new int[0];
        swappedIndices = new int[0];
        rangeIndices = new int[0];
        pivotIndex = -1;
    }
    
    // Array access methods
    public int get(int index) {
        return array[index];
    }
    
    public void set(int index, int value) {
        array[index] = value;
    }
    
    public int length() {
        return array.length;
    }
    
    public int[] getArray() {
        return Arrays.copyOf(array, array.length);
    }
    
    // Algorithm operation methods
    public boolean compare(int i, int j) {
        comparisons++;
        comparedIndices = new int[]{i, j};
        return array[i] < array[j];
    }
    
    public boolean compareLessThan(int i, int j) {
        comparisons++;
        comparedIndices = new int[]{i, j};
        return array[i] < array[j];
    }
    
    public boolean compareLessThanOrEqual(int i, int j) {
        comparisons++;
        comparedIndices = new int[]{i, j};
        return array[i] <= array[j];
    }
    
    public boolean compareGreaterThan(int i, int j) {
        comparisons++;
        comparedIndices = new int[]{i, j};
        return array[i] > array[j];
    }
    
    public void swap(int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
        swaps++;
        swappedIndices = new int[]{i, j};
    }
    
    public void nextStep() {
        currentStep++;
    }
    
    // Highlighting methods for visualization
    public void highlight(int... indices) {
        highlightedIndices = indices;
    }
    
    public void highlightRange(int start, int end) {
        rangeIndices = new int[end - start + 1];
        for (int i = 0; i < rangeIndices.length; i++) {
            rangeIndices[i] = start + i;
        }
    }
    
    public void setPivot(int index) {
        pivotIndex = index;
    }
    
    
    // Getters for visualization
    public int[] getHighlightedIndices() { return highlightedIndices; }
    public int[] getComparedIndices() { return comparedIndices; }
    public int[] getSwappedIndices() { return swappedIndices; }
    public int[] getRangeIndices() { return rangeIndices; }
    public int getPivotIndex() { return pivotIndex; }
    
    // Statistics
    public int getComparisons() { return comparisons; }
    public int getSwaps() { return swaps; }
    public int getCurrentStep() { return currentStep; }
    
    public boolean isSorted() {
        for (int i = 1; i < array.length; i++) {
            if (array[i] < array[i - 1]) {
                return false;
            }
        }
        return true;
    }
}
