
<div align="center">

# 🟡 CONNECT FOUR AI 🔴

### Think Ahead. Make Your Move. Connect Four.

**An Intelligent Strategy Game Powered by Alpha–Beta Pruning and Monte Carlo Tree Search**

<br>

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Artificial Intelligence](https://img.shields.io/badge/Artificial%20Intelligence-1E3A5F?style=for-the-badge)
![Java Swing](https://img.shields.io/badge/Java%20Swing-2563EB?style=for-the-badge)
![Project](https://img.shields.io/badge/Academic%20Project-22A06B?style=for-the-badge)

<br>

![Alpha Beta](https://img.shields.io/badge/Alpha--Beta-6366F1?style=flat-square)
![MCTS](https://img.shields.io/badge/MCTS-0D9488?style=flat-square)
![Board](https://img.shields.io/badge/Board-6%20x%207-F59E0B?style=flat-square)
![Course](https://img.shields.io/badge/CS1360-64748B?style=flat-square)

<br>

**CS1360 · Artificial Intelligence · Term Project**

Imam Mohammad Ibn Saud Islamic University  
College of Computer and Information Sciences  
Computer Science Department

**Supervised by Dr. Hanan Alsouly**

<br>

*Two players. Seven columns. Four in a row. Countless decisions.*

---

**[The Game](#the-game) · [Features](#features) · [AI Agents](#meet-the-ai-agents) · [Results](#experimental-results) · [Getting Started](#getting-started) · [Team](#meet-the-team)**

</div>

---

## 🎮 Welcome to Connect Four AI

Connect Four is a classic strategy game where every move matters.

While the rules are simple, selecting the right column requires planning, decision-making, and anticipating an opponent's next move.

**Connect Four AI** explores how artificial intelligence approaches these decisions using two search techniques:

- **Minimax with Alpha–Beta Pruning** — explores future moves while eliminating unnecessary branches.
- **Monte Carlo Tree Search (MCTS)** — evaluates possible moves through repeated game simulations.

Developed in **Java**, the project combines a shared game engine, interactive Java Swing interfaces, and automated AI experiments.

Our objective is to compare the decision-making performance of both algorithms under different search configurations.

### Project at a Glance

| Detail | Description |
|:--|:--|
| **Programming Language** | Java |
| **User Interface** | Java Swing |
| **Game Board** | 6 rows × 7 columns |
| **AI Techniques** | Alpha–Beta Pruning and MCTS |
| **Gameplay Modes** | Human vs Human, Human vs AI, AI vs AI |
| **Experimental Configurations** | 3 search depths and 3 simulation budgets |
| **Development Tools** | VS Code, Git, GitHub |
| **Course** | CS1360 — Artificial Intelligence |

---

## 🏆 The Game

### The Goal

Be the first player to connect **four tokens of the same color** horizontally, vertically, or diagonally.

<div align="center">

```text
             CONNECT FOUR

       1   2   3   4   5   6   7

       ·   ·   ·   ·   ·   ·   ·
       ·   ·   ·   ·   ·   ·   ·
       ·   ·   ·   ·   ·   ·   ·
       ·   ·   ·   ·   ·   ·   ·
       ·   ·   ·   R   ·   ·   ·
       ·   Y   Y   Y   Y   R   ·

              YELLOW WINS!
```

*Y = Yellow · R = Red · · = Empty*

</div>

### How to Play

1. Select a column from the seven available columns.
2. A token falls into the lowest empty position.
3. Players alternate turns.
4. Four connected tokens in any valid direction result in a win.
5. If the board fills without a winner, the game ends in a draw.

### Player Representation

| Player | Color | Role | Board Value |
|:--|:--:|:--:|:--:|
| Player 1 | 🟡 Yellow | MAX | `1` |
| Player 2 | 🔴 Red | MIN | `2` |
| Empty Cell | — | — | `0` |

The board is represented internally as a `6 × 7` integer matrix.

---

## ✨ Features

| Feature | Description |
|:--|:--|
| **Interactive Game Board** | 6 × 7 Java Swing interface |
| **Move Validation** | Rejects invalid and full-column moves |
| **Gravity-Based Placement** | Tokens occupy the lowest available position |
| **Win Detection** | Horizontal, vertical, and diagonal checking |
| **Draw Detection** | Identifies a full board without a winner |
| **Alpha–Beta Agent** | Depth-limited Minimax search |
| **MCTS Agent** | Simulation-based tree search |
| **Multiple Game Modes** | Human vs Human, Human vs AI, and AI vs AI |
| **Performance Evaluation** | Game outcomes and execution-time measurements |

---

## ⚙️ Behind the Game

### Game Engine

**Source:** `ConnectFourGame.java`

The game engine provides the shared rules and board operations used throughout the project.

Its main methods include:

| Method | Responsibility |
|:--|:--|
| `initiallizeBoard()` | Creates an empty board |
| `displayBoard()` | Prints the current board |
| `isValidMove()` | Validates the selected column |
| `makeMove()` | Places a token into the board |
| `checkWinner()` | Detects four connected tokens |
| `isDraw()` | Checks whether the board is full |
| `playGame()` | Handles the console turn sequence |

### Game Flow

```mermaid
flowchart TD
    A["Start Game"] --> B["Initialize Board"]
    B --> C["Display Board"]
    C --> D["Choose Column"]
    D --> E{"Valid Move?"}
    E -->|No| D
    E -->|Yes| F["Drop Token"]
    F --> G{"Win or Draw?"}
    G -->|No| H["Switch Player"]
    H --> C
    G -->|Yes| I["Game Over"]

    style A fill:#2563EB,color:#FFFFFF,stroke:#2563EB
    style I fill:#FBBF24,color:#111827,stroke:#F59E0B
```

The graphical interfaces use the same underlying board mechanics for token placement and game-ending conditions.

---

## 🧠 Meet the AI Agents

### 01. Alpha–Beta Pruning

**Source:** `Alpha_Beta.java`

Alpha–Beta Pruning is an optimization of the Minimax algorithm.

The agent explores future moves, evaluates possible board states, and eliminates search branches that cannot affect the final decision.

Its implementation includes:

- MAX and MIN decisions.
- Recursive Minimax search.
- Alpha–Beta pruning.
- Depth-limited exploration.
- Heuristic evaluation.
- Move simulation and undo operations.

**Search depths:** `2` · `6` · `10`

#### Heuristic Evaluation

The heuristic examines groups of four consecutive cells and assigns scores based on their contents.

| Configuration | MAX Score | MIN Score |
|:--|--:|--:|
| Four matching tokens | +10,000 | -10,000 |
| Three matching tokens, one empty | +100 | -100 |
| Two matching tokens, two empty | +10 | -10 |
| Other configurations | 0 | 0 |

The final evaluation score is calculated across horizontal, vertical, and diagonal groups.

### 02. Monte Carlo Tree Search

**Source:** `MCTS.java`

MCTS explores possible moves through repeated simulations rather than fixed-depth Minimax search.

The algorithm follows four stages:

| Stage | Description |
|:--|:--|
| **Selection** | Traverses the tree using UCT to select a promising child |
| **Expansion** | Adds a child node for an untried legal move |
| **Simulation** | Plays a random continuation from the selected state |
| **Backpropagation** | Updates visit and outcome statistics |

**Simulation budgets:** `100` · `1,000` · `2,000`

The agent selects its final move based on the number of visits recorded for the root's child nodes.

---

## 🕹️ Choose Your Game Mode

### Human vs Human

**Source:** `ConnectFourGUI_HvH.java`

Two human players compete using the Java Swing interface.

The interface displays the board, allows column selection, updates player turns, and announces the winning player or a draw.

### Human vs AI

**Source:** `ConnectFourGUI_HvA.java`

A human competes against the Alpha–Beta agent.

- **Human:** Yellow (MAX)
- **AI:** Red (MIN)
- **AI Search Depth:** 6

The AI selects a move after the human completes a valid turn.

### AI vs AI

**Source:** `Experiments.java`

Automated matches compare different AI configurations.

The experiment code records:

- Selected moves.
- Winning player or draw.
- Total number of moves.
- Total game execution time.
- Average decision time for each agent.

---

## 📊 Experimental Results

The team evaluated three categories of AI matchups.

| Experiment | Matchup | Purpose |
|:--:|:--|:--|
| 01 | Alpha–Beta vs Alpha–Beta | Compare search depths |
| 02 | MCTS vs MCTS | Compare simulation budgets |
| 03 | Best Alpha–Beta vs Best MCTS | Compare the selected configurations |

### Round 01 · Alpha–Beta vs Alpha–Beta

Six matches were reported using search depths of 2, 6, and 10.

| Search Depth | Games | Wins | Losses | Win Rate |
|:--:|:--:|:--:|:--:|:--:|
| 2 | 4 | 1 | 3 | 25% |
| **6** | **4** | **3** | **1** | **75%** |
| 10 | 4 | 2 | 2 | 50% |

**Best observed configuration: Depth 6**

Depth 6 achieved the highest win rate in the reported matches while requiring less decision time than depth 10.

### Round 02 · MCTS vs MCTS

Six matches were reported using different simulation budgets.

| Simulations | Games | Wins | Losses | Win Rate |
|:--:|:--:|:--:|:--:|:--:|
| 100 | 4 | 0 | 4 | 0% |
| **1,000** | **4** | **4** | **0** | **100%** |
| 2,000 | 4 | 2 | 2 | 50% |

**Best observed configuration: 1,000 simulations**

The 1,000-simulation configuration achieved the highest win rate in the reported MCTS comparisons.

### Final Round · Alpha–Beta vs MCTS

The strongest observed configurations were selected for two head-to-head games:

**Alpha–Beta:** Depth 6  
**MCTS:** 1,000 simulations

| Game | MAX Agent | Winner | Total Moves | Game Time |
|:--:|:--|:--|--:|--:|
| 1 | Alpha–Beta | Alpha–Beta | 19 | 0.2195 s |
| 2 | MCTS | MCTS | 31 | 0.1102 s |

<div align="center">

### FINAL SCORE

# 1 — 1

**Alpha–Beta  |  MCTS**

*One victory for each algorithm*

</div>

Both algorithms won once while playing first as MAX.

These findings demonstrate the importance of search configuration, decision time, and starting-player assignment.

> **Research note:** The reported win rates are based on a small experimental sample. They do not establish universal superiority of either algorithm.

---

## 📁 Repository Structure

The repository contains the following Java source files:

```text
Connect-Four-AI/
│
├── Alpha_Beta.java
├── ConnectFourGame.java
├── ConnectFourGUI_HvA.java
├── ConnectFourGUI_HvH.java
├── Experiments.java
├── MCTS.java
├── Main.java
│
└── README.md
```

### File Responsibilities

| File | Purpose |
|:--|:--|
| `Alpha_Beta.java` | Alpha–Beta search and heuristic evaluation |
| `ConnectFourGame.java` | Game state and shared rules |
| `ConnectFourGUI_HvA.java` | Human vs AI GUI |
| `ConnectFourGUI_HvH.java` | Human vs Human GUI |
| `Experiments.java` | AI vs AI experiments |
| `MCTS.java` | Monte Carlo Tree Search implementation |
| `Main.java` | Console board initialization and display |
| `README.md` | Project documentation |

The repository also includes compiled `.class` files from development.

---

## 🚀 Getting Started

### Requirements

- Java Development Kit (JDK)
- Visual Studio Code or another Java-compatible IDE
- Java development extensions

### Clone the Repository

```bash
git clone https://github.com/ghadhalomar-arch/Connect-Four-AI.git
cd Connect-Four-AI
```

### Compile the Project

```bash
javac *.java
```

### Run the Current Main Class

```bash
java Main
```

The current `Main.java` initializes and prints the empty 6 × 7 game board in the console.

The graphical interfaces are implemented in separate Java classes:

- `ConnectFourGUI_HvH`
- `ConnectFourGUI_HvA`

These classes provide GUI constructors and can be launched from a Java entry point that instantiates the corresponding interface.

The AI experiment routines are available as static methods in `Experiments.java` and can be called from a Java entry point.

---

## 👩‍💻 Meet the Team

Developed by three Computer Science students at **Imam Mohammad Ibn Saud Islamic University**.

| Team Member | Contribution |
|:--|:--|
| **Ghada Alomar** | Game Mechanics & Comparative Testing |
| **Sadeem Al-Nahdi** | Alpha–Beta Pruning |
| **Aryam Alshehri** | MCTS & Human vs AI |

**Team Leader:** Aryam Alshehri  
**Course:** CS1360 — Artificial Intelligence  
**Section:** 372  
**Course Instructor:** Dr. Hanan Alsouly  
**Academic Year:** 2026–2027

---

## 📚 Academic Project

This project was developed for the Artificial Intelligence course at Imam Mohammad Ibn Saud Islamic University.

The project work includes Java source code, AI agents, experimental evaluations, a technical report, a presentation, and a game demonstration.

---

## © Copyright & Academic License

Copyright (CC) 2026 Ghada Alomar, Sadeem Al-Nahdi, Aryam Alshehri.

This software was developed as part of a project for CS1360 course at Imam Mohammad ibn Saud Islamic University.

Permission is granted to use, copy, and modify this software for educational and non-commercial research purposes only, provided that proper attribution is given to the authors and the university.

Commercial use, sublicensing, or redistribution for profit is prohibited without prior written approval from Imam Mohammad ibn Saud Islamic University.

This program is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.

The above copyright notice and this permission notice shall be included in all copies or substantial portions of the Software.

---

<div align="center">

### 🏆 GAME OVER!

**Four in a Row. Intelligence in Every Move.**

🟡 🔴 🟡 🔴 🟡 🔴 🟡

<br>

**Built with Java · Powered by Artificial Intelligence**

**Ghada · Sadeem · Aryam**

<sub>Supervised by Dr. Hanan Alsouly</sub>

<br>

<sub>CS1360 · Imam Mohammad Ibn Saud Islamic University · © 2026</sub>

</div>
