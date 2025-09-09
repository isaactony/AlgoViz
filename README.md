# Algorithm Visualizer

A comprehensive Java Swing application for visualizing sorting, pathfinding, and recursion algorithms with interactive controls and real-time animations.

![Algorithm Visualizer](https://img.shields.io/badge/Java-17+-blue) ![License](https://img.shields.io/badge/License-MIT-green) ![Build](https://img.shields.io/badge/Build-Maven-orange)
<img width="2380" height="1772" alt="image" src="https://github.com/user-attachments/assets/343a6d9c-b364-405f-ad81-dd88ad60e8c1" />


## Features

### Sorting Algorithms
- **Bubble Sort** - Compare adjacent elements and swap if needed
- **Insertion Sort** - Build sorted array one element at a time
- **Selection Sort** - Find minimum element and place at beginning
- **Merge Sort** - Divide and conquer with recursive merging
- **Quick Sort** - Partition around pivot element
- **Heap Sort** - Use heap data structure for sorting

### Pathfinding Algorithms
- **Dijkstra's Algorithm** - Find shortest path in weighted graphs
- **A* Search** - Informed search with heuristic functions
  - Manhattan Distance Heuristic
  - Euclidean Distance Heuristic
- **Interactive Grid** - Click to add/remove walls, drag to move start/goal

### Recursion Demonstrations
- **Tower of Hanoi** - Classic recursive puzzle with optimal solution visualization

## Getting Started

### Prerequisites
- Java 17 or higher
- Maven 3.6 or higher

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/yourusername/algorithm-visualizer.git
   cd algorithm-visualizer
   ```

2. **Build the project**
   ```bash
   mvn clean compile
   ```

3. **Run the application**
   ```bash
   mvn exec:java
   ```

## How to Play

### General Controls
- **Space** - Play/Pause animation
- **N** - Step through algorithm one step at a time
- **R** - Reset to initial state
- **S** - Shuffle/Randomize data

### Sorting Tab
1. **Select Algorithm**: Choose from dropdown menu
2. **Adjust Size**: Use size slider (5-100 elements)
3. **Control Speed**: Adjust speed slider (1x-10x)
4. **Watch**: Observe color-coded comparisons, swaps, and pivots
5. **Metrics**: View step count, comparisons, swaps, and completion status

**Color Legend:**
- **Blue** - Normal elements
- **Yellow** - Elements being compared
- **Red** - Elements being swapped
- **Green** - Highlighted elements
- **Purple** - Pivot element (Quick Sort)
- **Light Blue** - Active range (Merge Sort)

### Pathfinding Tab
1. **Select Algorithm**: Choose Dijkstra or A* Search
2. **Choose Heuristic**: Select Manhattan or Euclidean (for A*)
3. **Set Grid Size**: Adjust grid dimensions (5x5 to 50x50)
4. **Create Obstacles**: 
   - **Left Click** - Toggle walls
   - **Right Click** - Set start/goal positions
   - **Drag** - Move start/goal positions
5. **Generate Walls**: Use "Generate Walls" button for random obstacles
6. **Run Algorithm**: Watch the pathfinding process unfold

**Color Legend:**
- **Light Gray** - Empty cells
- **Dark Gray** - Walls/obstacles
- **Green** - Start position (S)
- **Red** - Goal position (G)
- **Yellow** - Frontier (nodes to explore)
- **Cyan** - Visited nodes
- **Purple** - Final path

### Recursion Tab
1. **Select Disk Count**: Choose number of disks (3-8)
2. **Watch**: Observe the optimal solution (2^n - 1 moves)
3. **Learn**: See how recursion solves the problem step by step

**Visual Elements:**
- **Colored Disks** - Different sizes with distinct colors
- **Towers A, B, C** - Three pegs for disk movement
- **Move Counter** - Track progress toward optimal solution

## Algorithm Complexity

| Algorithm | Time Complexity | Space Complexity | Notes |
|-----------|----------------|------------------|-------|
| **Bubble Sort** | O(n²) | O(1) | Stable, in-place |
| **Insertion Sort** | O(n²) | O(1) | Stable, adaptive |
| **Selection Sort** | O(n²) | O(1) | Unstable, in-place |
| **Merge Sort** | O(n log n) | O(n) | Stable, divide & conquer |
| **Quick Sort** | O(n log n) avg, O(n²) worst | O(1) | Unstable, in-place |
| **Heap Sort** | O(n log n) | O(1) | Unstable, in-place |
| **Dijkstra** | O((V + E) log V) | O(V) | Shortest path |
| **A*** | O(b^d) | O(b^d) | Informed search |
| **Tower of Hanoi** | O(2^n) | O(n) | Recursive solution |

## UI Features

### Interactive Elements
- **Real-time Metrics** - Live step counting and performance statistics
- **Speed Control** - Adjustable animation speed from 1x to 10x
- **Step-by-step Mode** - Pause and step through algorithms manually
- **Visual Feedback** - Color-coded states for easy understanding
- **Responsive Design** - Adapts to different window sizes

### Keyboard Shortcuts
- `Space` - Toggle play/pause
- `N` - Next step
- `R` - Reset
- `S` - Shuffle

## Architecture

### Core Components
- **AnimationClock** - Central timing system for algorithm steps
- **Tickable Interface** - Allows step-by-step algorithm execution
- **BasePanel** - Common UI controls and layout
- **Canvas Components** - Custom rendering for each algorithm type

### Module Structure
```
src/main/java/com/algoviz/
├── core/           # Core animation and timing
├── sorting/        # Sorting algorithms and visualization
├── pathfinding/   # Pathfinding algorithms and grid
├── recursion/     # Recursion demos (Tower of Hanoi)
├── ui/            # User interface components
└── config/        # Configuration management
```

## Development

### Building from Source
```bash
# Compile
mvn compile

# Run tests
mvn test

# Package
mvn package

# Run with Maven
mvn exec:java
```

### Adding New Algorithms
1. Implement the `Tickable` interface
2. Create visualization logic in appropriate canvas
3. Add to algorithm selector in panel
4. Update documentation

## Educational Use

This visualizer is perfect for:
- **Computer Science Education** - Understanding algorithm behavior
- **Interview Preparation** - Visualizing sorting and searching
- **Algorithm Analysis** - Comparing performance characteristics
- **Interactive Learning** - Hands-on algorithm exploration

## Contributing

Contributions are welcome! Please feel free to submit:
- Bug reports
- Feature requests
- Algorithm implementations
- UI improvements
- Documentation updates

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## Acknowledgments

- Java Swing framework for UI components
- Maven for build management
- Open source algorithm implementations
- Educational algorithm visualization concepts

---

**Happy Algorithm Learning!**

*Built with Java Swing*
