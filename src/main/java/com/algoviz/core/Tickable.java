package com.algoviz.core;

/**
 * Interface for algorithms that can be stepped through one tick at a time.
 * This allows for controlled animation and stepping functionality.
 */
public interface Tickable {
    /**
     * Execute one step of the algorithm.
     * @return true if the algorithm has more steps, false if completed
     */
    boolean tick();
    
    /**
     * Reset the algorithm to its initial state.
     */
    void reset();
    
    /**
     * Check if the algorithm is currently running.
     * @return true if running, false if paused or completed
     */
    boolean isRunning();
    
    /**
     * Get the current step number.
     * @return the current step count
     */
    int getCurrentStep();
    
    /**
     * Get the total number of steps (if known).
     * @return total steps, or -1 if unknown
     */
    int getTotalSteps();
}
