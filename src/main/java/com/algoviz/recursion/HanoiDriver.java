package com.algoviz.recursion;

import com.algoviz.core.Tickable;
import java.util.ArrayList;
import java.util.List;

/**
 * Tower of Hanoi algorithm implementation with step-by-step visualization.
 */
public class HanoiDriver implements Tickable {
    private final HanoiModel hanoiModel;
    private List<Move> moves;
    private int currentMoveIndex = 0;
    private boolean isRunning = false;
    private boolean isCompleted = false;
    private int animationStep = 0;
    
    public HanoiDriver(HanoiModel hanoiModel) {
        this.hanoiModel = hanoiModel;
        generateMoves();
    }
    
    private void generateMoves() {
        moves = new ArrayList<>();
        generateMovesRecursive(hanoiModel.getDiskCount(), 0, 2, 1);
    }
    
    private void generateMovesRecursive(int n, int from, int to, int aux) {
        if (n == 1) {
            moves.add(new Move(from, to));
        } else {
            generateMovesRecursive(n - 1, from, aux, to);
            moves.add(new Move(from, to));
            generateMovesRecursive(n - 1, aux, to, from);
        }
    }
    
    @Override
    public boolean tick() {
        if (isCompleted || currentMoveIndex >= moves.size()) {
            return false;
        }
        
        isRunning = true;
        
        if (animationStep == 0) {
            // Start move animation
            Move move = moves.get(currentMoveIndex);
            hanoiModel.moveDisk(move.from, move.to);
            animationStep = 1;
            return true;
        } else if (animationStep == 1) {
            // Complete move animation
            hanoiModel.nextAnimationPhase();
            animationStep = 2;
            return true;
        } else {
            // Move completed, move to next
            hanoiModel.nextAnimationPhase();
            hanoiModel.nextStep();
            currentMoveIndex++;
            animationStep = 0;
            
            if (currentMoveIndex >= moves.size()) {
                isCompleted = true;
                isRunning = false;
                return false;
            }
            
            return true;
        }
    }
    
    @Override
    public void reset() {
        currentMoveIndex = 0;
        animationStep = 0;
        isRunning = false;
        isCompleted = false;
        hanoiModel.reset();
        generateMoves();
    }
    
    @Override
    public boolean isRunning() {
        return isRunning;
    }
    
    @Override
    public int getCurrentStep() {
        return hanoiModel.getCurrentStep();
    }
    
    @Override
    public int getTotalSteps() {
        return moves.size() * 3; // Each move takes 3 animation steps
    }
    
    private static class Move {
        int from, to;
        
        Move(int from, int to) {
            this.from = from;
            this.to = to;
        }
        
        @Override
        public String toString() {
            return String.format("Move from %c to %c", 'A' + from, 'A' + to);
        }
    }
}
