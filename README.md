# Artificial Intelligence Projects

A collection of two Java-based artificial intelligence projects developed
as part of university coursework in Artificial Intelligence at the
University of Ioannina.

The projects demonstrate classical AI search algorithms, heuristic search,
pathfinding, adversarial search, recursive decision-making and
algorithmic problem-solving.

Both projects were developed collaboratively by a team of two students.

---

## Table of Contents

- [Projects](#projects)
- [Technologies](#technologies)
- [Artificial Intelligence Concepts](#artificial-intelligence-concepts)
- [Algorithms and Complexity](#algorithms-and-complexity)
- [Data Structures](#data-structures)
- [Input Validation](#input-validation)
- [Manual Testing](#manual-testing)
- [Post-Submission Improvements](#post-submission-improvements)
- [Software Development Skills](#software-development-skills)
- [Project Structure](#project-structure)
- [Getting Started](#getting-started)
- [Academic Information](#academic-information)
- [Team Contribution](#team-contribution)
- [Copyright](#copyright)

---

## Projects

### 1. Maze Pathfinding — Uniform Cost Search and A*

A console-based pathfinding application that compares Uniform Cost
Search (UCS) and A* Search in randomly generated two-dimensional mazes.

Both algorithms operate on identical maze configurations, allowing
a direct comparison of their path costs and number of node expansions.

The objective is to find a minimum-cost path between a user-defined
starting position and a goal position.

#### Features

- Configurable N × N maze size.
- Random obstacle generation.
- Configurable obstacle probability.
- User-defined start and goal coordinates.
- Eight possible movement directions.
- Horizontal, vertical and diagonal movement.
- Bidirectional teleportation between two opposite corners.
- Uniform Cost Search implementation.
- A* Search implementation.
- Chebyshev distance heuristic.
- Teleportation-aware heuristic calculation.
- Path reconstruction using parent nodes.
- Path cost calculation.
- Node expansion counting.
- Console-based maze visualization.
- Detection of unreachable goals.
- Input validation.

#### Maze Representation

The maze is represented using a two-dimensional array of Cell objects.

| Symbol | Description |
| --- | --- |
| S | Starting position |
| G | Goal position |
| X | Obstacle |
| * | Intermediate cell on the resulting path |
| . | Available cell |

The starting position, goal position and teleportation corners
are always kept free of obstacles.

#### Movement Rules

The search algorithms support eight possible movement directions.

| Movement | Cost |
| --- | --- |
| Up | 1 |
| Down | 1 |
| Left | 1 |
| Right | 1 |
| Upper-left diagonal | 1 |
| Upper-right diagonal | 1 |
| Lower-left diagonal | 1 |
| Lower-right diagonal | 1 |
| Teleportation | 2 |

Teleportation is available between the following positions:

- Bottom-left corner: (N - 1, 0)
- Top-right corner: (0, N - 1)

Teleportation is bidirectional and has a fixed cost of 2.

#### Uniform Cost Search (UCS)

Uniform Cost Search expands nodes according to their accumulated
path cost.

The evaluation function is:

    f(n) = g(n)

Where:

- g(n) is the accumulated cost from the starting position to node n.

The algorithm maintains a frontier of available nodes and selects
the node with the lowest accumulated cost.

A two-dimensional cost matrix stores the lowest discovered cost
for reaching each maze cell.

Nodes associated with outdated, higher-cost paths are skipped.

UCS does not use a heuristic function.

#### A* Search

A* combines the accumulated path cost with an estimated remaining
cost to the goal.

The evaluation function is:

    f(n) = g(n) + h(n)

Where:

- g(n) is the accumulated path cost.
- h(n) is the estimated remaining cost.
- f(n) is the estimated total path cost.

Nodes are inserted into the frontier according to their evaluation
values.

When two nodes have equal evaluation values, the node with the
lower accumulated path cost is prioritized.

#### Heuristic Function — Chebyshev Distance

The original implementation initially experimented with Euclidean
distance.

However, because diagonal movements have the same cost as horizontal
and vertical movements, Euclidean distance can overestimate the
remaining path cost.

Chebyshev distance was selected instead:

    h(n) = max(|goalX - x|, |goalY - y|)

Chebyshev distance is suitable for grid-based environments where
horizontal, vertical and diagonal movements have equal costs.

For example:

    Start = (0, 0)
    Goal  = (3, 4)

    h(n) = max(3, 4) = 4

In an obstacle-free environment, the goal can be reached using
three diagonal movements and one horizontal movement.

#### Teleportation-Aware Heuristic

The A* implementation also considers whether teleportation could
provide a lower-cost route to the goal.

The heuristic evaluates three alternatives:

1. Direct Chebyshev distance to the goal.
2. Travel to the bottom-left corner, teleport to the top-right
   corner and continue towards the goal.
3. Travel to the top-right corner, teleport to the bottom-left
   corner and continue towards the goal.

The minimum estimated cost among these alternatives is selected.

Using C(a, b) to represent Chebyshev distance, P and Q to represent
the teleportation corners, and G to represent the goal:

    h(n) = min(
        C(n, G),
        C(n, P) + 2 + C(Q, G),
        C(n, Q) + 2 + C(P, G)
    )

This prevents the heuristic from ignoring potentially shorter
routes through the teleportation mechanism.

The heuristic provides a lower bound on the remaining path cost
because obstacles are ignored in these distance estimates.

#### Path Reconstruction

Each search node stores a reference to its parent node.

When the goal is reached, the algorithm follows these references
backwards to reconstruct the resulting path.

Intermediate cells belonging to the path are marked with '*'.

A direct teleportation between the start and goal positions does
not produce intermediate path markers.

#### Main Classes

| Class | Responsibility |
| --- | --- |
| Main | User input, maze initialization and algorithm comparison |
| Maze | Maze generation, cell validation and visualization |
| Cell | Coordinates, obstacle status and path representation |
| Node | Search state, accumulated cost and parent reference |
| UCS | Uniform Cost Search implementation |
| Astar | A* Search and heuristic calculation |

#### Experimental Results

The following results were obtained during manual testing of the
portfolio version using Eclipse and JDK 17.

Both algorithms were executed on the same maze configuration
within each experiment.

| Scenario | Maze Size | Obstacle Probability | UCS Cost | A* Cost | UCS Expansions | A* Expansions |
| --- | --- | --- | --- | --- | --- | --- |
| Without obstacles | 5 × 5 | 0.0 | 4 | 4 | 24 | 4 |
| With obstacles | 10 × 10 | 0.2 | 9 | 9 | 77 | 9 |
| Large maze | 30 × 30 | 0.2 | 28 | 28 | 716 | 133 |
| Teleportation | 5 × 5 | 0.0 | 2 | 2 | 4 | 1 |

#### Node Expansion Comparison

| Scenario | UCS Expansions | A* Expansions | Expansion Reduction |
| --- | --- | --- | --- |
| Without obstacles | 24 | 4 | 83.33% |
| With obstacles | 77 | 9 | 88.31% |
| Large maze | 716 | 133 | 81.42% |
| Teleportation | 4 | 1 | 75.00% |

In all four successful search experiments, both algorithms found
paths with identical minimum costs.

A* expanded significantly fewer nodes in these experiments due to
its use of heuristic information.

The algorithms may produce different paths with the same optimal
cost when multiple minimum-cost solutions exist.

The maze generation process is randomized. Therefore, results for
mazes containing obstacles may vary between executions.

These results describe node expansion counts rather than measured
execution time.

#### Screenshots

**Maze Without Obstacles**

![Maze Without Obstacles](docs/screenshots/maze-without-obstacles.png)

**Maze With Obstacles — UCS**

![Maze With Obstacles UCS](docs/screenshots/maze-with-obstacles-ucs.png)

**Maze With Obstacles — A\***

![Maze With Obstacles A Star](docs/screenshots/maze-with-obstacles-astar.png)

**Large Maze — UCS**

![Large Maze UCS](docs/screenshots/maze-large-ucs.png)

**Large Maze — A\***

![Large Maze A Star](docs/screenshots/maze-large-astar.png)

**Teleportation**

![Maze Teleportation](docs/screenshots/maze-teleportation.png)

**Unreachable Goal — UCS**

![No Path UCS](docs/screenshots/maze-no-path-ucs.png)

**Unreachable Goal — A\***

![No Path A Star](docs/screenshots/maze-no-path-astar.png)

**Input Validation**

![Maze Input Validation](docs/screenshots/maze-input-validation.png)

---

### 2. Minimax Board Game

A console-based strategy game in which a human player competes
against a computer-controlled opponent using the Minimax algorithm.

The game follows a custom set of academic game rules and differs
from traditional Tic-Tac-Toe.

The computer evaluates possible future game states through recursive
adversarial search and additional tactical move selection rules.

#### Features

- Custom 4 × 3 game board.
- Human versus computer gameplay.
- Randomized initial board configuration.
- Recursive Minimax algorithm.
- MAX and MIN player representation.
- Depth-based terminal state evaluation.
- Horizontal, vertical and diagonal pattern detection.
- Immediate winning move detection.
- Opponent threat detection.
- Tactical blocking strategy.
- Board copying for move simulation.
- Available move generation.
- Input validation.
- Win and draw detection.
- Console-based board visualization.

#### Game Representation

The game board is represented using a two-dimensional character array
containing four rows and three columns.

| Symbol | Description |
| --- | --- |
| X | MAX — Computer player |
| O | MIN — Human player |
| . | Empty position |

The initial board contains one X and one O, placed randomly in
non-adjacent positions.

The computer-controlled MAX player always makes the first move
after initialization.

An example initial board is:

        0 1 2
    0   X . .
    1   . . .
    2   . . .
    3   . . O

#### Game Rules

The players take turns placing their corresponding symbols in
available board positions.

Unlike traditional Tic-Tac-Toe, the winning conditions are based
on alternating symbol patterns.

| Pattern | Result |
| --- | --- |
| XOX | MAX wins |
| OXO | MIN wins |
| XOX and OXO simultaneously | Draw |
| Full board without a winning pattern | Draw |

Winning patterns can appear horizontally, vertically or diagonally.

The game terminates immediately when a winning pattern or draw
condition is detected.

#### Minimax Algorithm

Minimax is a recursive adversarial search algorithm used for
two-player competitive games.

The algorithm assumes two opposing objectives:

- MAX attempts to maximize the evaluated score.
- MIN attempts to minimize the evaluated score.

The implementation recursively explores available moves and
evaluates terminal game states.

MAX selects the highest evaluation value, while MIN selects
the lowest evaluation value.

The recursive search terminates when a win or draw condition
is detected.

#### Terminal State Evaluation

The evaluation function considers both the game result and
the search depth.

| Terminal State | Evaluation |
| --- | --- |
| MAX victory | 10 - depth |
| MIN victory | depth - 10 |
| Simultaneous winning patterns | 0 |
| Full board without a winner | 0 |

This scoring approach encourages MAX to prefer faster victories
and delay unavoidable defeats.

For example:

    MAX wins at depth 2: 10 - 2 = 8
    MAX wins at depth 5: 10 - 5 = 5

The earlier victory receives a higher score.

Similarly:

    MIN wins at depth 2: 2 - 10 = -8
    MIN wins at depth 5: 5 - 10 = -5

From the perspective of MAX, the later defeat receives a higher
evaluation and is therefore preferable when defeat is unavoidable.

#### Computer Move Selection Strategy

The computer uses a combination of recursive Minimax evaluation
and additional tactical rules.

Its move selection process includes:

1. Searching for an immediate winning move.
2. Detecting and blocking an immediate opponent victory.
3. Identifying potential OXO threats.
4. Rejecting moves that expose MAX to an immediate defeat.
5. Evaluating remaining candidate moves using Minimax.
6. Selecting the candidate with the highest evaluated score.
7. Selecting the first available move if no preferred candidate
   has been identified.

These tactical checks are part of the original academic
implementation.

The recursive Minimax implementation does not use Alpha-Beta
Pruning, a depth limit or a heuristic evaluation of non-terminal
states.

The overall computer strategy is Minimax-based and includes
additional rule-based filtering of candidate moves.

#### Board State Simulation

Before evaluating a potential move, the application creates a
copy of the current board.

The move is applied to the copied board, allowing the algorithm
to explore future states without modifying the actual game board.

This approach separates hypothetical game states from the
current gameplay state.

#### Main Classes

| Class | Responsibility |
| --- | --- |
| Main | Application entry point |
| Board | Board representation, game rules, Minimax and move selection |
| Game | Gameplay flow, user interaction and result announcement |
| Move | Representation of a board position |

#### Screenshots

**Board Initialization and Input Validation**

![Minimax Input Validation](docs/screenshots/minimax-input-validation.png)

**Non-Numeric Input Validation**

![Minimax Non Numeric Input](docs/screenshots/minimax-non-numeric-input.png)

**Game Over — MAX Victory**

![Minimax Game Over](docs/screenshots/minimax-game-over.png)

---

## Technologies

| Technology | Purpose |
| --- | --- |
| Java | Core programming language |
| Java SE Standard Library | Collections, console input and randomization |
| JDK 17 | Development and execution environment |
| Eclipse IDE | Development and manual testing |
| Git | Version control |
| GitHub | Source code hosting and portfolio presentation |

Both projects use standard Java functionality without external
libraries or frameworks.

---

## Artificial Intelligence Concepts

The projects demonstrate fundamental concepts in classical
Artificial Intelligence.

### State-Space Search

The maze is represented as a search space consisting of cells
that can be reached through valid movements.

Each search node represents a position, accumulated path cost
and reference to its predecessor.

### Uninformed Search

Uniform Cost Search explores available nodes using accumulated
path costs without estimating their distance from the goal.

### Informed Search

A* uses heuristic information to prioritize nodes that are
estimated to lead towards a lower-cost solution.

### Heuristic Design

Chebyshev distance was selected according to the movement
costs of the maze environment.

The heuristic was extended to account for teleportation.

### Adversarial Search

The Minimax board game models a competitive environment where
two players have opposing objectives.

The computer considers possible future actions and responses
from both players.

### Recursive Decision-Making

Minimax recursively explores hypothetical game states until
terminal conditions are reached.

Evaluation values are propagated backwards through the
recursive calls.

### Rule-Based Decision-Making

The board game combines Minimax with tactical checks for
immediate victories, opponent threats and candidate move
selection.

---

## Algorithms and Complexity

| Algorithm | Main Implementation Technique |
| --- | --- |
| Uniform Cost Search | Lowest accumulated cost selection |
| A* Search | Heuristic-based ordered frontier |
| Chebyshev Distance | Coordinate distance calculation |
| Path Reconstruction | Parent reference traversal |
| Minimax | Recursive game-tree exploration |
| Pattern Detection | Horizontal, vertical and diagonal scanning |

### Search Algorithm Implementation

Both maze search algorithms use ArrayList-based frontiers
and two-dimensional cost matrices.

UCS selects the lowest-cost node through sequential search.

A* maintains its frontier in ascending evaluation order
through ordered insertion.

These frontier operations require linear-time processing
in the size of the frontier in the worst case.

The implementations preserve the data structures selected
for the original academic assignment.

### Heuristic Calculation

Chebyshev distance is calculated using a fixed number of
arithmetic and comparison operations.

The teleportation-aware heuristic also evaluates a fixed
number of alternatives.

Time complexity per heuristic calculation: O(1).

### Path Reconstruction

The resulting path is reconstructed by following parent
references from the goal towards the starting position.

Time complexity: O(L), where L is the number of nodes
in the reconstructed path.

### Minimax Complexity

The theoretical worst-case time complexity of standard
Minimax is:

    O(b^d)

Where:

- b is the branching factor.
- d is the maximum search depth.

The actual implementation also includes the cost of board
copying, move generation and terminal state evaluation.

The 4 × 3 board provides a finite search space, allowing
recursive exploration without a predefined depth limit.

The additional tactical checks may reduce the number of
candidate moves evaluated by Minimax.

---

## Data Structures

| Data Structure | Usage |
| --- | --- |
| Two-dimensional arrays | Maze, cost matrices and game board |
| ArrayList | Search frontiers and available moves |
| Parent references | Search path reconstruction |
| Node objects | Search state representation |
| Cell objects | Maze cell representation |
| Move objects | Board move representation |

---

## Input Validation

Both applications include input validation to prevent
invalid user actions.

### Maze Pathfinding

- Maze size must be at least 2 × 2.
- Obstacle probability must be between 0 and 1.
- Starting coordinates must be within the maze boundaries.
- Goal coordinates must be within the maze boundaries.
- Non-numeric input is handled.
- Invalid values are rejected and requested again.

### Minimax Board Game

- Row coordinates must be between 0 and 3.
- Column coordinates must be between 0 and 2.
- Occupied positions cannot be selected.
- Negative coordinates are rejected.
- Non-numeric input is handled.
- Invalid moves do not modify the board.

---

## Manual Testing

Both projects were manually executed in Eclipse using JDK 17.

Representative scenarios were examined to verify their main
functionality.

### Maze Pathfinding

| Scenario | Observed Result |
| --- | --- |
| Maze without obstacles | Matching minimum path costs |
| Maze with random obstacles | Matching minimum path costs |
| Larger maze configuration | Matching minimum path costs |
| Direct teleportation | Correct path cost of 2 |
| Unreachable goal | Both algorithms report no path |
| Invalid maze size | Input rejected |
| Invalid obstacle probability | Input rejected |
| Invalid start and goal coordinates | Input rejected |
| Non-numeric maze size | Input rejected |

### Minimax Board Game

| Scenario | Observed Result |
| --- | --- |
| Random board initialization | Correct initial board |
| Initial X and O placement | Non-adjacent positions |
| Computer move selection | Valid computer moves |
| Negative coordinates | Input rejected |
| Out-of-bounds coordinates | Input rejected |
| Occupied positions | Input rejected |
| Non-numeric input | Input rejected |
| Completed gameplay | Correct termination |
| MAX winning pattern | Correct winner announcement |

Screenshots of representative execution scenarios are included
in the documentation directory.

Testing was performed manually rather than through an automated
unit testing framework included in the repository.

The documented manual tests are representative and do not
constitute exhaustive testing of every possible maze or
board configuration.

---

## Post-Submission Improvements

Following the original academic submissions, both projects
were reviewed and refined with AI-assisted development support
for professional portfolio presentation.

The improvements focused on code readability, naming
conventions, input handling and consistency with the
documented game rules.

The original algorithms, data structures, project architecture
and academic objectives were preserved.

### Maze Pathfinding Improvements

- Replaced Greeklish comments with English comments.
- Improved variable and method naming conventions.
- Improved source code formatting.
- Added protection against non-numeric user input.
- Corrected spelling errors in console messages.
- Removed student identification information.

The original UCS and A* implementations, movement rules,
teleportation mechanism and Chebyshev-based heuristic
were preserved.

### Minimax Board Game Improvements

- Replaced Greeklish comments with English comments.
- Improved variable and method naming conventions.
- Improved source code formatting.
- Added protection against non-numeric user input.
- Removed student identification information.
- Corrected Minimax evaluation of simultaneous winning patterns.

The simultaneous appearance of XOX and OXO is now evaluated
as a draw within Minimax, consistently with the original
documented game rules and winner detection logic.

The original recursive algorithm, tactical move selection
strategy, board representation and gameplay rules were preserved.

### General Improvements

- Consistent code formatting.
- Improved code readability.
- Organized repository structure.
- Manual verification of representative scenarios.
- Technical documentation.
- Gameplay and execution screenshots.

---

## Software Development Skills

This collection demonstrates experience with:

- Java Programming
- Object-Oriented Programming
- Artificial Intelligence
- State-Space Search
- Uniform Cost Search
- A* Search
- Heuristic Search
- Chebyshev Distance
- Pathfinding
- Minimax
- Adversarial Search
- Game Artificial Intelligence
- Recursive Algorithms
- Algorithm Analysis
- Data Structures
- Arrays and Collections
- Randomization
- Input Validation
- Debugging
- Code Refactoring
- Manual Testing
- Technical Documentation
- Team Collaboration
- Git and GitHub

---

## Project Structure

    artificial-intelligence-projects/
    |
    |-- maze-pathfinding/
    |   |-- src/
    |       |-- Astar.java
    |       |-- UCS.java
    |       |-- Cell.java
    |       |-- Maze.java
    |       |-- Node.java
    |       |-- Main.java
    |
    |-- minimax-board-game/
    |   |-- src/
    |       |-- Board.java
    |       |-- Game.java
    |       |-- Move.java
    |       |-- Main.java
    |
    |-- docs/
    |   |-- screenshots/
    |
    |-- README.md
    |-- .gitignore

Each project is maintained in a separate directory to
preserve its independent implementation and avoid conflicts
between classes with identical names.

---

## Getting Started

### Prerequisites

- Java Development Kit (JDK 17 recommended).
- A terminal or Java-compatible IDE.
- Git (optional, for cloning the repository).

### Clone the Repository

Clone or download the repository from GitHub.

Navigate to the `artificial-intelligence-projects` directory.

### Run Maze Pathfinding

```bash
mkdir maze-pathfinding/out
javac -d maze-pathfinding/out -sourcepath maze-pathfinding/src maze-pathfinding/src/Main.java
java -cp maze-pathfinding/out Main
```

Example input:

```text
5
0
0 0
4 4
```

Expected path costs:

```text
UCS: 4
A*:  4
```

### Run Minimax Board Game

```bash
mkdir minimax-board-game/out
javac -d minimax-board-game/out -sourcepath minimax-board-game/src minimax-board-game/src/Main.java
java -cp minimax-board-game/out Main
```

The player enters a row and column separated by a space.

For example:

```text
1 0
```

The selected position must be within the board boundaries
and must not already be occupied.

The commands above are intended to be executed from the
root directory of the repository.

### Running in Eclipse

1. Open Eclipse IDE.
2. Create two separate Java Projects.
3. Copy the corresponding Java source files into each
   project's src directory.
4. Configure both projects to use JDK 17.
5. Open Main.java in the desired project.
6. Select Run As > Java Application.

Both projects must be compiled separately because they
contain classes with the same name.

---

## Academic Information

- University: University of Ioannina
- Department: Computer Science and Engineering
- Course: Artificial Intelligence
- Project Type: Collaborative Academic Programming Assignments
- Development Team: 2 Students
- Programming Language: Java
- Number of Projects: 2
- Number of Java Source Files: 10

---

## Team Contribution

Both projects were collaboratively designed and implemented
by a team of two students.

Both team members contributed jointly to:

- Problem analysis.
- Algorithm selection.
- Algorithm implementation.
- Software design.
- Game logic implementation.
- Heuristic design.
- Debugging.
- Experimental evaluation.
- Testing.
- Academic report preparation.

The original projects were developed collaboratively as
university coursework and subsequently refined for portfolio
presentation.

The repository is published with the consent of both
team members.

---

## Copyright

This repository contains collaborative academic work presented
for educational and professional portfolio purposes.

The original assignment specifications and requirements are
attributed to their respective academic authors.

No open-source license is granted by this repository.

All applicable rights remain with their respective owners.

All rights reserved for the original student-developed source code and
documentation.

The student-developed projects may not be presented as another person's
own work or falsely attributed to someone other than their contributors.
Reuse or redistribution requires the permission of the relevant rights
holders, except as otherwise permitted by applicable law or the GitHub
platform terms.
