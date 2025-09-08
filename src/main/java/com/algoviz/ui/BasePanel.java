package com.algoviz.ui;

import com.algoviz.core.AnimationClock;
import javax.swing.*;
import java.awt.*;

/**
 * Base panel class providing common controls and layout for all algorithm visualizations.
 */
public abstract class BasePanel extends JPanel {
    protected AnimationClock animationClock;
    protected JComboBox<String> algorithmSelector;
    protected JButton playButton;
    protected JButton pauseButton;
    protected JButton stepButton;
    protected JButton resetButton;
    protected JButton shuffleButton;
    protected JSlider speedSlider;
    protected JSlider sizeSlider;
    protected JLabel speedLabel;
    protected JLabel sizeLabel;
    protected JLabel metricsLabel;
    
    protected JPanel controlPanel;
    protected JPanel canvasPanel;
    protected JPanel metricsPanel;
    
    public BasePanel(AnimationClock animationClock) {
        this.animationClock = animationClock;
        initializeComponents();
        setupLayout();
        setupEventHandlers();
    }
    
    private void initializeComponents() {
        // Algorithm selector
        algorithmSelector = new JComboBox<>();
        populateAlgorithmSelector();
        
        // Control buttons
        playButton = new JButton("Play");
        pauseButton = new JButton("Pause");
        stepButton = new JButton("Step");
        resetButton = new JButton("Reset");
        shuffleButton = new JButton("Shuffle");
        
        // Sliders
        speedSlider = new JSlider(1, 10, 1);
        speedSlider.setMajorTickSpacing(2);
        speedSlider.setMinorTickSpacing(1);
        speedSlider.setPaintTicks(true);
        speedSlider.setPaintLabels(true);
        
        sizeSlider = new JSlider(getMinSize(), getMaxSize(), getDefaultSize());
        sizeSlider.setMajorTickSpacing(getSizeTickSpacing());
        sizeSlider.setPaintTicks(true);
        sizeSlider.setPaintLabels(true);
        
        // Labels
        speedLabel = new JLabel("Speed: 1x");
        sizeLabel = new JLabel("Size: " + getDefaultSize());
        metricsLabel = new JLabel("Ready");
        
        // Panels
        controlPanel = new JPanel();
        canvasPanel = createCanvasPanel();
        metricsPanel = new JPanel();
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Control panel setup
        controlPanel.setLayout(new BorderLayout());
        controlPanel.setBorder(BorderFactory.createTitledBorder("Controls"));
        
        // Top row for algorithm selection and buttons
        JPanel topRow = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topRow.add(new JLabel("Algorithm:"));
        topRow.add(algorithmSelector);
        topRow.add(playButton);
        topRow.add(pauseButton);
        topRow.add(stepButton);
        topRow.add(resetButton);
        topRow.add(shuffleButton);
        
        // Bottom row for sliders
        JPanel bottomRow = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottomRow.add(speedLabel);
        bottomRow.add(speedSlider);
        bottomRow.add(new JSeparator(SwingConstants.VERTICAL));
        bottomRow.add(sizeLabel);
        bottomRow.add(sizeSlider);
        
        controlPanel.add(topRow, BorderLayout.NORTH);
        controlPanel.add(bottomRow, BorderLayout.SOUTH);
        
        // Metrics panel setup
        metricsPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        metricsPanel.setBorder(BorderFactory.createTitledBorder("Metrics"));
        metricsPanel.add(metricsLabel);
        
        // Add panels to main layout
        add(controlPanel, BorderLayout.NORTH);
        add(canvasPanel, BorderLayout.CENTER);
        add(metricsPanel, BorderLayout.SOUTH);
        
        // Set preferred sizes
        canvasPanel.setPreferredSize(new Dimension(1000, 700));
        controlPanel.setPreferredSize(new Dimension(1000, 100));
        metricsPanel.setPreferredSize(new Dimension(1000, 50));
    }
    
    private void setupEventHandlers() {
        // Play button
        playButton.addActionListener(e -> {
            animationClock.play();
            updateButtonStates();
        });
        
        // Pause button
        pauseButton.addActionListener(e -> {
            animationClock.pause();
            updateButtonStates();
        });
        
        // Step button
        stepButton.addActionListener(e -> {
            animationClock.step();
            updateButtonStates();
        });
        
        // Reset button
        resetButton.addActionListener(e -> {
            animationClock.reset();
            onReset();
            updateButtonStates();
        });
        
        // Shuffle button
        shuffleButton.addActionListener(e -> {
            onShuffle();
            updateButtonStates();
        });
        
        // Speed slider
        speedSlider.addChangeListener(e -> {
            int speed = speedSlider.getValue();
            animationClock.setSpeed(speed);
            speedLabel.setText("Speed: " + speed + "x");
        });
        
        // Size slider
        sizeSlider.addChangeListener(e -> {
            int size = sizeSlider.getValue();
            sizeLabel.setText("Size: " + size);
            onSizeChanged(size);
        });
        
        // Algorithm selector
        algorithmSelector.addActionListener(e -> {
            onAlgorithmChanged();
            updateButtonStates();
        });
        
        // Add animation clock listener
        animationClock.addListener(new AnimationClock.AnimationListener() {
            @Override
            public void onStepCompleted() {
                SwingUtilities.invokeLater(() -> {
                    updateMetrics();
                    canvasPanel.repaint();
                });
            }
            
            @Override
            public void onPlayStateChanged(boolean playing) {
                SwingUtilities.invokeLater(() -> updateButtonStates());
            }
            
            @Override
            public void onAlgorithmCompleted() {
                SwingUtilities.invokeLater(() -> {
                    updateButtonStates();
                    updateMetrics();
                });
            }
            
            @Override
            public void onReset() {
                SwingUtilities.invokeLater(() -> {
                    updateButtonStates();
                    updateMetrics();
                    canvasPanel.repaint();
                });
            }
        });
        
        updateButtonStates();
    }
    
    private void updateButtonStates() {
        boolean playing = animationClock.isPlaying();
        playButton.setEnabled(!playing);
        pauseButton.setEnabled(playing);
        stepButton.setEnabled(!playing);
    }
    
    // Abstract methods to be implemented by subclasses
    protected abstract void populateAlgorithmSelector();
    protected abstract JPanel createCanvasPanel();
    protected abstract void onAlgorithmChanged();
    protected abstract void onSizeChanged(int newSize);
    protected abstract void onShuffle();
    protected abstract void onReset();
    protected abstract void updateMetrics();
    
    // Default implementations for size-related methods
    protected int getMinSize() { return 5; }
    protected int getMaxSize() { return 100; }
    protected int getDefaultSize() { return 20; }
    protected int getSizeTickSpacing() { return 10; }
}
