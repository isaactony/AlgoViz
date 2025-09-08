package com.algoviz.core;

import javax.swing.Timer;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

/**
 * Central animation clock that controls the timing of algorithm steps.
 * Manages play/pause/step functionality and speed control.
 */
public class AnimationClock {
    private Timer timer;
    private Tickable currentAlgorithm;
    private boolean isPlaying = false;
    private int speedMultiplier = 1; // 1x to 10x speed
    private int baseDelay = 100; // Base delay in milliseconds
    
    private final List<AnimationListener> listeners = new ArrayList<>();
    
    public AnimationClock() {
        timer = new Timer(baseDelay, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (currentAlgorithm != null && isPlaying) {
                    boolean hasMoreSteps = currentAlgorithm.tick();
                    notifyStepCompleted();
                    
                    if (!hasMoreSteps) {
                        pause();
                        notifyAlgorithmCompleted();
                    }
                }
            }
        });
    }
    
    /**
     * Set the current algorithm to animate.
     */
    public void setAlgorithm(Tickable algorithm) {
        this.currentAlgorithm = algorithm;
    }
    
    /**
     * Start playing the animation.
     */
    public void play() {
        if (currentAlgorithm != null) {
            isPlaying = true;
            timer.start();
            notifyPlayStateChanged(true);
        }
    }
    
    /**
     * Pause the animation.
     */
    public void pause() {
        isPlaying = false;
        timer.stop();
        notifyPlayStateChanged(false);
    }
    
    /**
     * Execute a single step.
     */
    public void step() {
        if (currentAlgorithm != null) {
            boolean hasMoreSteps = currentAlgorithm.tick();
            notifyStepCompleted();
            
            if (!hasMoreSteps) {
                notifyAlgorithmCompleted();
            }
        }
    }
    
    /**
     * Reset the current algorithm.
     */
    public void reset() {
        pause();
        if (currentAlgorithm != null) {
            currentAlgorithm.reset();
            notifyReset();
        }
    }
    
    /**
     * Set the speed multiplier (1x to 10x).
     */
    public void setSpeed(int multiplier) {
        this.speedMultiplier = Math.max(1, Math.min(10, multiplier));
        timer.setDelay(baseDelay / speedMultiplier);
    }
    
    /**
     * Get the current speed multiplier.
     */
    public int getSpeed() {
        return speedMultiplier;
    }
    
    /**
     * Check if currently playing.
     */
    public boolean isPlaying() {
        return isPlaying;
    }
    
    /**
     * Add an animation listener.
     */
    public void addListener(AnimationListener listener) {
        listeners.add(listener);
    }
    
    /**
     * Remove an animation listener.
     */
    public void removeListener(AnimationListener listener) {
        listeners.remove(listener);
    }
    
    private void notifyStepCompleted() {
        for (AnimationListener listener : listeners) {
            listener.onStepCompleted();
        }
    }
    
    private void notifyPlayStateChanged(boolean playing) {
        for (AnimationListener listener : listeners) {
            listener.onPlayStateChanged(playing);
        }
    }
    
    private void notifyAlgorithmCompleted() {
        for (AnimationListener listener : listeners) {
            listener.onAlgorithmCompleted();
        }
    }
    
    private void notifyReset() {
        for (AnimationListener listener : listeners) {
            listener.onReset();
        }
    }
    
    /**
     * Interface for listening to animation events.
     */
    public interface AnimationListener {
        void onStepCompleted();
        void onPlayStateChanged(boolean playing);
        void onAlgorithmCompleted();
        void onReset();
    }
}
