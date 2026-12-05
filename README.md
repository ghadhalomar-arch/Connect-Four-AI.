
<div align="center">

# 🎮 CONNECT FOUR AI

### CS1360 · Artificial Intelligence · Term Project

**Exploring intelligent decision-making through Alpha–Beta Pruning and Monte Carlo Tree Search.**

<p>
  <img alt="Course: CS1360" src="https://img.shields.io/badge/COURSE-CS1360-475569?style=for-the-badge" />
  <img alt="Language: Java" src="https://img.shields.io/badge/JAVA-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" />
  <img alt="Project status: Implemented" src="https://img.shields.io/badge/STATUS-IMPLEMENTED-16A34A?style=for-the-badge" />
</p>

<p>
  <img alt="Algorithm: Alpha Beta" src="https://img.shields.io/badge/AI-ALPHA--BETA-6366F1?style=flat-square" />
  <img alt="Algorithm: MCTS" src="https://img.shields.io/badge/AI-MCTS-0D9488?style=flat-square" />
  <img alt="Board size" src="https://img.shields.io/badge/BOARD-6%20%C3%97%207-64748B?style=flat-square" />
</p>

**Imam Mohammad Ibn Saud Islamic University**  
College of Computer and Information Sciences · Computer Science Department

</div>

---

## 📌 Project Overview

**Connect Four AI** is a Java-based academic project designed to explore and compare intelligent decision-making techniques in a two-player strategy game.

The project implements two artificial intelligence algorithms:

- **Minimax with Alpha–Beta Pruning:** Uses depth-limited search and heuristic evaluation to select moves.
- **Monte Carlo Tree Search (MCTS):** Uses repeated simulations to explore possible moves and guide decision-making.

The system includes Connect Four game mechanics, player interaction, AI agents, and experimental comparisons.

| Project Detail | Information |
|:--|:--|
| **Course** | Artificial Intelligence (`CS1360`) |
| **Language** | Java |
| **Development Environment** | Visual Studio Code |
| **Board Size** | 6 rows × 7 columns |
| **AI Algorithms** | Alpha–Beta Pruning and MCTS |
| **Game Modes** | Human vs Human and Human vs AI and AI vs AI |
| **Academic Year** | 2026–2027 |

---

## 🎯 Project Objectives

The project aims to:

1. Implement the complete rules and mechanics of Connect Four.
2. Represent game states using a two-dimensional board.
3. Implement Minimax with Alpha–Beta Pruning.
4. Implement Monte Carlo Tree Search.
5. Support Human vs Human and Human vs AI and AI vs AI gameplay.
6. Evaluate different search depths and simulation counts.
7. Compare AI performance based on execution time and gameplay behavior.

---

## 🟡 Connect Four Rules

Connect Four is played on a vertical **6 × 7 board** by two players who alternate turns.

| Player | Color | Search Role | Board Value |
|:--|:--:|:--:|:--:|
| Player 1 | 🟡 Yellow | MAX | `1` |
| Player 2 | 🔴 Red | MIN | `2` |
| Empty Cell | ⚪ | — | `0` |

### Game Rules

- Each player selects one of seven columns.
- The selected token falls to the lowest available position.
- A move is invalid if the selected column is full or outside the board.
- A player wins by connecting four tokens horizontally, vertically, or diagonally.
- If the board becomes full without a winner, the game ends in a draw.

<details>
<summary><b>Example Connect Four Board</b></summary>

```text
      1  2  3  4  5  6  7
    +---------------------+
  1 | .  .  .  .  .  .  . |
  2 | .  .  .  .  .  .  . |
  3 | .  .  .  .  .  .  . |
  4 | .  .  .  .  .  .  . |
  5 | .  .  .  R  .  .  . |
  6 | .  Y  Y  Y  Y  R  . |
    +---------------------+

    Y = Yellow
    R = Red
    . = Empty
```

**Example:** Yellow wins by connecting four tokens horizontally.

</details>

---

## ⚙️ Game Mechanics

The game mechanics are implemented in Java and provide the shared environment used by both AI agents.

### Board Initialization and Display

- Initializes a 6 × 7 game board.
- Represents empty cells and player tokens.
- Displays the current game state.

### Legal Move Generation

- Validates the selected column.
- Checks whether the column contains an available position.
- Places tokens according to gravity.
- Rejects invalid moves.

### Terminal State Detection

The game checks for:

- Horizontal wins.
- Vertical wins.
- Diagonal wins in both directions.
- Draw conditions when no valid moves remain.

---

## 🧠 AI Algorithms

### 01 · Minimax with Alpha–Beta Pruning

Alpha–Beta Pruning is an optimization of the Minimax algorithm that reduces the number of game states explored during the search.

The algorithm uses:

- Maximizing and minimizing player decisions.
- Depth-limited search.
- Alpha and Beta bounds for pruning.
- A heuristic evaluation function for non-terminal states.

| Configuration | Values |
|:--|:--|
| Search Depth (`k`) | `2`, `6`, `10` |
| Search Strategy | Minimax |
| Optimization | Alpha–Beta Pruning |
| State Evaluation | Heuristic Evaluation Function |

### 02 · Monte Carlo Tree Search (MCTS)

MCTS is a search algorithm that evaluates possible decisions through repeated simulations.

The algorithm consists of four main stages:

1. **Selection:** Select a promising node.
2. **Expansion:** Add a new child node.
3. **Simulation:** Simulate a possible game outcome.
4. **Backpropagation:** Update statistics based on the simulation result.

| Configuration | Values |
|:--|:--|
| Simulations (`s`) | `100`, `1000`, `2000` |
| Search Strategy | Monte Carlo Tree Search |
| Main Stages | Selection, Expansion, Simulation, Backpropagation |

---

## 🎮 Game Modes

### Human vs Human

This mode allows two human players to compete against each other.

Both players take turns selecting a column until one player wins or the game ends in a draw.

### Human vs AI

This mode allows a human player to compete against an AI agent.

The human selects a column, while the AI determines its move using the selected algorithm.

### AI vs AI

This mode allows two AI agents or configurations to compete automatically.

It is used to evaluate and compare algorithm performance under different configurations.

---

## 📊 Experimental Evaluation

The project evaluates AI performance through three experiment categories.

| Experiment | Matchup | Objective |
|:--:|:--|:--|
| **01** | Alpha–Beta vs Alpha–Beta | Compare search depths |
| **02** | MCTS vs MCTS | Compare simulation counts |
| **03** | Best Alpha–Beta vs Best MCTS | Compare the best selected configurations |

### Evaluation Criteria

Performance is evaluated based on:

- **Execution Time:** Time required to complete the game.
- **Game Outcomes:** Wins, losses, and draws.
- **Gameplay Behavior:** Decisions and observed performance.
- **Configuration Comparison:** Effects of search depth and simulation budget.

The maximum execution time allowed per game is **30 minutes**.

Detailed experimental results, tables, graphs, and discussions are documented in the project report.

---

## 🗂️ Project Structure

The project is organized into Java classes responsible for the game mechanics, AI algorithms, and experimental evaluation.

| Component | Responsibility |
|:--|:--|
| `Main.java` | Application entry point |
| `ConnectFourGame.java` | Game board and game mechanics |
| `AlphaBetaAI.java` | Alpha–Beta search implementation |
| MCTS implementation | Monte Carlo Tree Search agent |
| `Experiments.java` | Experimental evaluation |
| `README.md` | Project documentation |

---

## ▶️ How to Run

### Requirements

- Java Development Kit (JDK)
- Visual Studio Code or another Java-supported IDE

### 1. Clone the Repository

```bash
git clone <REPOSITORY_URL>
```

### 2. Open the Project

Open the project folder in Visual Studio Code.

### 3. Compile the Java Source Files

From the directory containing the Java files:

```bash
javac *.java
```

### 4. Run the Application

```bash
java Main
```

**Note:** The commands assume that `Main.java` is the entry point and the Java files are located in the same directory. If the final project uses packages or a different entry point, adjust the commands accordingly.

---

## 🤝 Team Responsibilities

The project was developed collaboratively by three Computer Science students.

| Workstream | Responsibilities |
|:--|:--|
| **Game Mechanics & Comparative Testing** | Board representation, legal moves, win/draw detection, AI vs AI integration, and comparative experiments |
| **Alpha–Beta Pruning** | Minimax implementation, heuristic evaluation, depth configurations, and related experiments |
| **MCTS & Human vs AI** | MCTS implementation, simulation configurations, Human vs AI mode, and related experiments |

The team also collaborated on documentation, integration, testing, and the final presentation.

---

## 📦 Project Deliverables

The project deliverables include:

- **Java Source Code:** Game mechanics and AI implementations.
- **PDF Report:** Game representation, algorithms, experimental results, analysis, and conclusion.
- **PowerPoint Presentation:** Project overview and demonstration.
- **Live Demonstration:** Execution of the implemented system.

---

## 👩‍💻 Authors

Developed by:

- **Sadeem Alnahdi** — سديم النهدي
- **Ghada Alomar** — غاده العمر
- **Aryam Alshehri** — اريام الشهري

**Imam Mohammad Ibn Saud Islamic University**  
College of Computer and Information Sciences  
Artificial Intelligence — CS1360

---

## © Copyright & Academic License

**Copyright (CC) 2026 Sadeem Alnahdi, Ghada Alomar, Aryam Alshehri**

This software was developed as part of a project for CS1360 course at Imam Mohammad ibn Saud Islamic University.

Permission is granted to use, copy, and modify this software for educational and non-commercial research purposes only, provided that proper attribution is given to the authors and the university.

Commercial use, sublicensing, or redistribution for profit is prohibited without prior written approval from Imam Mohammad ibn Saud Islamic University.

This program is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.

The above copyright notice and this permission notice shall be included in all copies or substantial portions of the Software.

---

<div align="center">

**CONNECT FOUR AI**

<sub>CS1360 · Artificial Intelligence · Imam Mohammad Ibn Saud Islamic University · © 2026</sub>

</div>
