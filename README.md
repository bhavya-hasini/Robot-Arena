# 🤖 Robot Arena

A turn-based Java console game in which multiple players take turns controlling a robot inside a 7×7 arena. The objective is to survive as many rounds as possible while avoiding enemies and obstacles.

## 🎮 Game Overview

Robot Arena is a multiplayer, round-based console game. Each player plays one round using the same game session. Every round starts with a fresh arena, a new robot, and enemies.

Players control the robot using keyboard input. Enemies move after each valid robot move, so players must avoid collisions and survive for as many rounds as possible.

At the end of each player's round, their score is recorded. Once all players have played, the scores are sorted in descending order and displayed on a final leaderboard.

## 🕹️ Controls

| Key | Action |
|---|---|
| `W` | Move up |
| `A` | Move left |
| `S` | Move down |
| `D` | Move right |
| `Q` | Quit the current round |

Moves that would take the robot outside the arena or into a wall are ignored.

## 🗺️ Arena

The game world is represented by a two-dimensional `char[][]` array. The arena has a fixed size of **7 × 7**.

| Symbol | Meaning |
|---|---|
| `R` | Player's robot |
| `E` | Enemy |
| `#` | Wall |
| `.` | Empty field |

Example arena:

```text
# . . . . . #
. . . E . . .
. # . . . # .
. . . R . . .
. # . . . # .
. . . . E . .
# . . . . . #
```

## 🏆 Scoring and Leaderboard

- A player's score is the number of rounds survived during their round.
- Each player contributes exactly one score to the scoreboard.
- After all players have completed their rounds, scores are sorted from highest to lowest.
- The leaderboard displays each player's name and score.

The sorting algorithm is implemented manually rather than using Java's built-in sorting methods.

## 🔄 Game Flow

1. The game asks how many players will participate.
2. Each player enters their name.
3. The player completes one round in a newly initialized arena.
4. The player's score is stored and the current scoreboard is displayed.
5. The process repeats for the remaining players.
6. All scores are sorted in descending order.
7. The final leaderboard is displayed.

A round ends when the robot collides with an enemy or the player chooses to quit.

## 🚀 Getting Started

### Prerequisites

- Java Development Kit (JDK)
- A Java IDE or terminal

### Run the Game

1. Clone the repository:

   ```bash
   git clone <repository-url>
   ```

2. Open the project in your preferred Java IDE, or navigate to the project directory in a terminal.
3. Compile the Java source files.
4. Run the class containing the `main` method.

> **Note:** Adjust the compile and run commands to match your project's package structure and main class.

---

**Good luck — and survive the arena! 🤖**
