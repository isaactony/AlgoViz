package com.algoviz.recursion;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/**
 * Model representing the Tower of Hanoi puzzle state.
 */
public class HanoiModel {
    private List<Stack<Integer>> towers;
    private int diskCount;
    private int moveCount = 0;
    private int currentStep = 0;
    private boolean isCompleted = false;
    
    // Animation state
    private int movingDisk = -1;
    private int fromTower = -1;
    private int toTower = -1;
    private int animationPhase = 0; // 0: lift, 1: move, 2: place
    
    public HanoiModel(int diskCount) {
        this.diskCount = diskCount;
        this.towers = new ArrayList<>();
        
        // Initialize three towers
        for (int i = 0; i < 3; i++) {
            towers.add(new Stack<>());
        }
        
        // Place all disks on the first tower (largest at bottom)
        for (int i = diskCount; i >= 1; i--) {
            towers.get(0).push(i);
        }
        
        resetCounters();
    }
    
    private void resetCounters() {
        moveCount = 0;
        currentStep = 0;
        isCompleted = false;
        movingDisk = -1;
        fromTower = -1;
        toTower = -1;
        animationPhase = 0;
    }
    
    public void reset() {
        // Clear all towers
        for (Stack<Integer> tower : towers) {
            tower.clear();
        }
        
        // Place all disks on the first tower
        for (int i = diskCount; i >= 1; i--) {
            towers.get(0).push(i);
        }
        
        resetCounters();
    }
    
    public void moveDisk(int fromTower, int toTower) {
        if (isValidMove(fromTower, toTower)) {
            int disk = towers.get(fromTower).pop();
            towers.get(toTower).push(disk);
            moveCount++;
            currentStep++;
            
            // Set animation state
            this.movingDisk = disk;
            this.fromTower = fromTower;
            this.toTower = toTower;
            this.animationPhase = 0;
        }
    }
    
    public boolean isValidMove(int fromTower, int toTower) {
        if (fromTower < 0 || fromTower >= 3 || toTower < 0 || toTower >= 3) {
            return false;
        }
        
        if (towers.get(fromTower).isEmpty()) {
            return false;
        }
        
        if (towers.get(toTower).isEmpty()) {
            return true;
        }
        
        int topFrom = towers.get(fromTower).peek();
        int topTo = towers.get(toTower).peek();
        
        return topFrom < topTo;
    }
    
    public void nextAnimationPhase() {
        animationPhase++;
        if (animationPhase > 2) {
            animationPhase = 0;
            movingDisk = -1;
            fromTower = -1;
            toTower = -1;
        }
    }
    
    public void nextStep() {
        currentStep++;
    }
    
    public boolean isCompleted() {
        return towers.get(2).size() == diskCount;
    }
    
    // Getters
    public List<Stack<Integer>> getTowers() {
        return towers;
    }
    
    public int getDiskCount() {
        return diskCount;
    }
    
    public int getMoveCount() {
        return moveCount;
    }
    
    public int getCurrentStep() {
        return currentStep;
    }
    
    public int getMovingDisk() {
        return movingDisk;
    }
    
    public int getFromTower() {
        return fromTower;
    }
    
    public int getToTower() {
        return toTower;
    }
    
    public int getAnimationPhase() {
        return animationPhase;
    }
    
    public int getOptimalMoveCount() {
        return (int) Math.pow(2, diskCount) - 1;
    }
}
