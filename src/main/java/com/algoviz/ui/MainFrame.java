package com.algoviz.ui;

import com.algoviz.core.AnimationClock;
import com.algoviz.sorting.SortingPanel;
import com.algoviz.pathfinding.PathfindingPanel;
import com.algoviz.recursion.RecursionPanel;
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

/**
 * Main application frame containing the tabbed interface.
 */
public class MainFrame extends JFrame {
    private JTabbedPane tabbedPane;
    private AnimationClock animationClock;
    
    public MainFrame() {
        initializeFrame();
        createMenuBar();
        createTabbedPane();
        setupKeyboardShortcuts();
        
        setSize(1200, 900);
        setLocationRelativeTo(null);
    }
    
    private void initializeFrame() {
        setTitle("Algorithm Visualizer");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        // Initialize animation clock
        animationClock = new AnimationClock();
    }
    
    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        
        // File menu
        JMenu fileMenu = new JMenu("File");
        fileMenu.setMnemonic(KeyEvent.VK_F);
        
        JMenuItem saveConfigItem = new JMenuItem("Save Configuration");
        saveConfigItem.setMnemonic(KeyEvent.VK_S);
        saveConfigItem.addActionListener(e -> saveConfiguration());
        
        JMenuItem loadConfigItem = new JMenuItem("Load Configuration");
        loadConfigItem.setMnemonic(KeyEvent.VK_L);
        loadConfigItem.addActionListener(e -> loadConfiguration());
        
        JMenuItem screenshotItem = new JMenuItem("Screenshot");
        screenshotItem.setMnemonic(KeyEvent.VK_C);
        screenshotItem.addActionListener(e -> takeScreenshot());
        
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.setMnemonic(KeyEvent.VK_X);
        exitItem.addActionListener(e -> System.exit(0));
        
        fileMenu.add(saveConfigItem);
        fileMenu.add(loadConfigItem);
        fileMenu.addSeparator();
        fileMenu.add(screenshotItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);
        
        // Help menu
        JMenu helpMenu = new JMenu("Help");
        helpMenu.setMnemonic(KeyEvent.VK_H);
        
        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.setMnemonic(KeyEvent.VK_A);
        aboutItem.addActionListener(e -> showAboutDialog());
        
        JMenuItem shortcutsItem = new JMenuItem("Keyboard Shortcuts");
        shortcutsItem.setMnemonic(KeyEvent.VK_K);
        shortcutsItem.addActionListener(e -> showShortcutsDialog());
        
        helpMenu.add(shortcutsItem);
        helpMenu.addSeparator();
        helpMenu.add(aboutItem);
        
        menuBar.add(fileMenu);
        menuBar.add(helpMenu);
        
        setJMenuBar(menuBar);
    }
    
    private void createTabbedPane() {
        tabbedPane = new JTabbedPane();
        
        // Create panels for each algorithm category
        SortingPanel sortingPanel = new SortingPanel(animationClock);
        PathfindingPanel pathfindingPanel = new PathfindingPanel(animationClock);
        RecursionPanel recursionPanel = new RecursionPanel(animationClock);
        
        tabbedPane.addTab("Sorting", sortingPanel);
        tabbedPane.addTab("Pathfinding", pathfindingPanel);
        tabbedPane.addTab("Recursion", recursionPanel);
        
        add(tabbedPane, BorderLayout.CENTER);
    }
    
    private void setupKeyboardShortcuts() {
        addKeyListener(new KeyListener() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_SPACE:
                        if (animationClock.isPlaying()) {
                            animationClock.pause();
                        } else {
                            animationClock.play();
                        }
                        break;
                    case KeyEvent.VK_N:
                        animationClock.step();
                        break;
                    case KeyEvent.VK_R:
                        animationClock.reset();
                        break;
                    case KeyEvent.VK_S:
                        // Shuffle/randomize - handled by individual panels
                        break;
                }
            }
            
            @Override
            public void keyReleased(KeyEvent e) {}
            
            @Override
            public void keyTyped(KeyEvent e) {}
        });
        
        setFocusable(true);
    }
    
    private void saveConfiguration() {
        // TODO: Implement configuration saving
        JOptionPane.showMessageDialog(this, "Configuration saving not yet implemented");
    }
    
    private void loadConfiguration() {
        // TODO: Implement configuration loading
        JOptionPane.showMessageDialog(this, "Configuration loading not yet implemented");
    }
    
    private void takeScreenshot() {
        // TODO: Implement screenshot functionality
        JOptionPane.showMessageDialog(this, "Screenshot functionality not yet implemented");
    }
    
    private void showAboutDialog() {
        String message = "Algorithm Visualizer v1.0.0\n\n" +
                        "A Java Swing application for visualizing algorithms:\n" +
                        "• Sorting algorithms (Bubble, Insertion, Selection, Merge, Quick, Heap)\n" +
                        "• Pathfinding algorithms (Dijkstra, A*)\n" +
                        "• Recursion demos (Tower of Hanoi)\n\n" +
                        "Built with Java 17+ and Swing";
        
        JOptionPane.showMessageDialog(this, message, "About", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void showShortcutsDialog() {
        String message = "Keyboard Shortcuts:\n\n" +
                        "Space - Play/Pause\n" +
                        "N - Step\n" +
                        "R - Reset\n" +
                        "S - Shuffle/Randomize\n\n" +
                        "Use the control panels for more options.";
        
        JOptionPane.showMessageDialog(this, message, "Keyboard Shortcuts", JOptionPane.INFORMATION_MESSAGE);
    }
    
    public AnimationClock getAnimationClock() {
        return animationClock;
    }
}
