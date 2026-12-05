
<div align="center">

# 🟡 CONNECT FOUR AI 🔴

### Think Ahead. Make Your Move. Connect Four.

**An Intelligent Strategy Game Powered by Alpha–Beta Pruning & Monte Carlo Tree Search**

<br>

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Artificial Intelligence](https://img.shields.io/badge/Artificial_Intelligence-1E3A5F?style=for-the-badge)
![Java Swing](https://img.shields.io/badge/Java_Swing-2563EB?style=for-the-badge)
![Completed](https://img.shields.io/badge/Completed-22A06B?style=for-the-badge)

<br>

![Alpha-Beta](https://img.shields.io/badge/Alpha--Beta-6366F1?style=flat-square)
![MCTS](https://img.shields.io/badge/MCTS-0D9488?style=flat-square)
![Board](https://img.shields.io/badge/6_×_7_Board-FBBF24?style=flat-square)
![CS1360](https://img.shields.io/badge/CS1360-64748B?style=flat-square)

<br>

**CS1360 — Artificial Intelligence | Term Project**

Imam Mohammad Ibn Saud Islamic University  
College of Computer and Information Sciences  
Computer Science Department

**Supervised by Dr. Hanan Alsouly**

---

*Two players. Seven columns. Four in a row. One winning strategy.*

</div>

## 🎮 Welcome to Connect Four AI!

Connect Four may look like a simple game, but choosing the right move requires strategy, planning, and intelligent decision-making.

**Connect Four AI** is a Java-based game developed to explore how artificial intelligence can make strategic decisions in a competitive environment.

Our project brings together two AI algorithms:

- **Alpha–Beta Pruning** — Thinking ahead by exploring possible moves.
- **Monte Carlo Tree Search (MCTS)** — Learning which moves are promising through simulations.

We implemented the game mechanics, designed an interactive interface using **Java Swing**, and conducted experiments to compare the performance of both algorithms.

The goal? Discover how different AI strategies perform when playing the same game.

---

## 🏆 The Challenge

The objective is simple:

**Connect four tokens of the same color before your opponent does!**

<div align="center">

```text
       1  2  3  4  5  6  7

       ⚫ ⚫ ⚫ ⚫ ⚫ ⚫ ⚫
       ⚫ ⚫ ⚫ ⚫ ⚫ ⚫ ⚫
       ⚫ ⚫ ⚫ ⚫ ⚫ ⚫ ⚫
       ⚫ ⚫ ⚫ ⚫ ⚫ ⚫ ⚫
       ⚫ ⚫ ⚫ 🔴 ⚫ ⚫ ⚫
       ⚫ 🟡 🟡 🟡 🟡 🔴 ⚫

              YELLOW WINS!
```

</div>

### How to Play

1. Select one of the seven columns.
2. Drop your token into the board.
3. The token falls to the lowest available position.
4. Take turns with your opponent.
5. Connect four tokens horizontally, vertically, or diagonally to win.

If the board becomes full without a winner, the game ends in a draw.

### Meet the Players

| Player | Token | Role | Board Value |
|:--|:--:|:--:|:--:|
| Player 1 | 🟡 Yellow | MAX | `1` |
| Player 2 | 🔴 Red | MIN | `2` |
| Empty Cell | ⚫ | — | `0` |

---

## ✨ What's Inside?

Our system combines traditional game mechanics with artificial intelligence.

| Feature | Description |
|:--|:--|
| 🎲 Interactive Board | A 6 × 7 Connect Four game board |
| 🕹️ Multiple Game Modes | Human vs Human, Human vs AI, and AI vs AI |
| 🧠 Intelligent Opponents | Alpha–Beta Pruning and MCTS |
| ✅ Move Validation | Prevents invalid and full-column moves |
| 🏆 Win Detection | Checks horizontal, vertical, and diagonal connections |
| 🤝 Draw Detection | Detects when no legal moves remain |
| 🖥️ Graphical Interface | Built using Java Swing |
| 📊 AI Experiments | Compares performance across search configurations |

---

## ⚙️ Behind the Game

### Game Engine

**File:** `ConnectFourGame.java`

Before the AI can make decisions, the game needs a reliable environment.

The game engine handles:

- Board initialization and representation.
- Legal move validation.
- Gravity-based token placement.
- Turn management.
- Win and draw detection.
- Game progression.

The board is represented using a two-dimensional integer array, allowing the game state to be updated after every move.

### How the Game Works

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
    G -->|Yes| I["Game Over!"]

    style A fill:#2563EB,color:#fff,stroke:#2563EB
    style I fill:#FBBF24,color:#111827,stroke:#F59E0B
```

---

## 🧠 Meet Our AI Players

### 🔵 Player One: Alpha–Beta Pruning

**File:** `Alpha_Beta.java`

Alpha–Beta Pruning improves Minimax by exploring future game states and eliminating branches that cannot change the final decision.

Instead of searching the entire game tree, the algorithm uses a depth limit and heuristic evaluation to estimate the quality of possible moves.

**Search depths tested:**

`Depth 2` · `Depth 6` · `Depth 10`

#### Heuristic Evaluation

The evaluation function assigns scores based on groups of four consecutive cells.

| Configuration | MAX Score | MIN Score |
|:--|--:|--:|
| Four matching tokens | +10,000 | -10,000 |
| Three tokens + one empty cell | +100 | -100 |
| Two tokens + two empty cells | +10 | -10 |
| Other configurations | 0 | 0 |

The algorithm attempts to maximize the score for Yellow (MAX) and minimize it for Red (MIN).

### 🟣 Player Two: Monte Carlo Tree Search

**File:** `MCTS.java`

MCTS takes a different approach.

Instead of relying on a fixed-depth search, it explores game possibilities through repeated simulations.

The algorithm follows four main stages:

| Stage | Purpose |
|:--|:--|
| Selection | Choose a promising node |
| Expansion | Explore a new possible move |
| Simulation | Play out a possible game |
| Backpropagation | Update statistics based on the outcome |

**Simulation counts tested:**

`100` · `1,000` · `2,000`

After completing the simulations, MCTS selects the move associated with the highest number of visits.

---

## 🕹️ Choose Your Game Mode

The project supports three gameplay modes.

### 01. Human vs Human

**File:** `ConnectFourGUI_HvH.java`

Challenge another player!

Two human players take turns selecting columns through the Java Swing interface.

### 02. Human vs AI

**File:** `ConnectFourGUI_HvA.java`

Think you can outsmart the AI?

Play as Yellow (MAX) against the Alpha–Beta AI controlling Red (MIN).

The AI uses **search depth 6**, selected based on the experimental results.

### 03. AI vs AI

**File:** `Experiments.java`

Let the algorithms compete!

This mode runs automated games to compare AI configurations and measure their performance.

---

## 📊 The AI Showdown

To compare our AI approaches, we conducted three categories of experiments:

| Experiment | Matchup |
|:--:|:--|
| 01 | Alpha–Beta vs Alpha–Beta |
| 02 | MCTS vs MCTS |
| 03 | Best Alpha–Beta vs Best MCTS |

The experiments recorded game outcomes, number of moves, execution time, and average decision time.

### Round 1 — Alpha–Beta vs Alpha–Beta

Six games were conducted using different search depths.

| Depth | Games | Wins | Win Rate |
|:--:|:--:|:--:|:--:|
| 2 | 4 | 1 | 25% |
| **6** | **4** | **3** | **75%** |
| 10 | 4 | 2 | 50% |

**Winner of Round 1: Depth 6**

Depth 6 achieved the highest observed win rate while requiring less computation than depth 10.

### Round 2 — MCTS vs MCTS

Six games were conducted using different simulation budgets.

| Simulations | Games | Wins | Win Rate |
|:--:|:--:|:--:|:--:|
| 100 | 4 | 0 | 0% |
| **1,000** | **4** | **4** | **100%** |
| 2,000 | 4 | 2 | 50% |

**Winner of Round 2: 1,000 Simulations**

The 1,000-simulation configuration achieved the highest observed win rate in the tested MCTS matchups.

### Final Round — Alpha–Beta vs MCTS

The selected configurations faced each other in two head-to-head games.

**Alpha–Beta:** Depth 6  
**MCTS:** 1,000 Simulations

| Game | Starting Agent (MAX) | Winner | Moves | Time |
|:--:|:--|:--|--:|--:|
| 1 | Alpha–Beta | Alpha–Beta | 19 | 0.2195 s |
| 2 | MCTS | MCTS | 31 | 0.1102 s |

### Final Result: 1–1

Both algorithms won one game when assigned the MAX role.

The results demonstrate how different approaches can achieve competitive performance, while highlighting the importance of search configuration and execution time.

> **Note:** These outcomes are based on the project's experimental sample and do not establish that either algorithm is universally stronger.

---

## 📁 Project Structure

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

| File | Responsibility |
|:--|:--|
| `Main.java` | Main application entry point |
| `ConnectFourGame.java` | Game engine and mechanics |
| `Alpha_Beta.java` | Alpha–Beta AI agent |
| `MCTS.java` | MCTS AI agent |
| `ConnectFourGUI_HvH.java` | Human vs Human GUI |
| `ConnectFourGUI_HvA.java` | Human vs AI GUI |
| `Experiments.java` | Automated AI experiments |
| `README.md` | Project documentation |

---

## 🚀 Getting Started

### Requirements

- Java Development Kit (JDK)
- Visual Studio Code or another Java-compatible IDE
- Java development extensions

### Clone the Project

```bash
git clone https://github.com/ghadhalomar-arch/Connect-Four-AI.git
```

```bash
cd Connect-Four-AI
```

### Launch the Game

1. Open the project in Visual Studio Code.
2. Ensure Java support is installed.
3. Open the Java entry point for the desired game mode.
4. Run the application using the IDE.
5. Start playing or evaluating the AI agents.

---

## 👩‍💻 The Team Behind the Game

This project was developed by three Computer Science students at Imam Mohammad Ibn Saud Islamic University.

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

This project was developed as part of the Artificial Intelligence course at Imam Mohammad Ibn Saud Islamic University.

The project includes Java source code, experimental results, a technical report, a presentation, and a live demonstration.

---

## © Copyright & Academic License

Copyright (CC) 2026 Ghada Alomar, Sadeem Al-Nahdi, Aryam Alshehri.

This software was developed as part of a project for CS1360 course at Imam Mohammad ibn Saud Islamic University.

Permission is granted to use, copy, and modify this software for educational and non-commercial research purposes only, provided that proper attribution is given to the authors and the university.

Commercial use, sublicensing, or redistribution for profit is prohibited without prior written approval from Imam Mohammad Ibn Saud Islamic University.

This program is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.

The above copyright notice and this permission notice shall be included in all copies or substantial portions of the Software.

---

<div align="center">

### 🏆 GAME OVER!

**Four in a Row. Intelligence in Every Move.**

🟡 🔴 🟡 🔴 🟡 🔴 🟡

<br>

**Built with Java · Powered by Artificial Intelligence**

Made by **Ghada · Sadeem · Aryam**

<sub>Supervised by Dr. Hanan Alsouly</sub>

<br>

<sub>CS1360 · Imam Mohammad Ibn Saud Islamic University · © 2026</sub>

</div>
