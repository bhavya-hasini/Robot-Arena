
# 🕹️ Programming Assignment: Robot Arena (Round-Based Edition)

 - Read these instructions carefully
 - A skelleton of the program is provided
 - You must implement the missing features
 - You must not remove any of the provided code (methods, classes, etc.)
 - Of course, you can add your own methods
 - The program must compile and run without errors
---

## 🎯 Goal of the Assignment

Create a **round-based console game** where multiple players take turns playing the same game.

- **Each round is played by exactly one player**
- After each round, the player’s score is stored
- At the end of the session, all scores are **sorted and displayed**

This assignment combines **many programming topics studied so far** and gives meaning to the scoring system.

---

## 🔁 Game Structure (Very Important)

The program is divided into **two levels**:

### 1️⃣ Session Level (Outer Loop)
- Controls **multiple players**
- Stores scores of all players
- Sorts and prints the scoreboard

### 2️⃣ Round Level (Inner Game)
- One complete game played by **one player**
- Fresh arena, robot, and enemies
- Ends with *Game Over* or *Quit*

---

## 🧭 Program Flow

1. Ask how many players will play 
2. FOR each player:
   - Ask for player name
   - Play **one round**
   - Store the score
   - Print the scoreboard 
3. Sort all scores (descending)
4. Print the final scoreboard
5. End program

---

## 🗺️ Game World (Arena)

- The arena is stored in a **2D array** (`char[][]`)
- Arena size: **7 × 7**

### Symbols Used

| Symbol | Meaning |
|------|--------|
| `R` | Robot (player) |
| `E` | Enemy |
| `#` | Wall |
| `.` | Empty field |

### Example Arena

    # . . . . . #
    . . . E . . .
    . # . . . # .
    . . . R . . .
    . # . . . # .
    . . . . E . .
    # . . . . . #

---

## 🤖 Robot (Player)

The robot is represented by an **object**.

### Robot properties:
- Name
- X position
- Y position
- Alive status (`boolean`)

### Rules:
- The robot starts in the **center of the arena**
- The robot is controlled by the player

---

## 👾 Enemies

- Enemies are represented as **objects**
- Stored in an **array of Enemy objects**
- Each enemy has:
  - X position
  - Y position
- Enemies move **after every robot move**

---

## ⌨️ Controls (Input via Scanner)

| Key | Action |
|---|---|
| `W` | Move up |
| `A` | Move left |
| `S` | Move down |
| `D` | Move right |
| `Q` | Quit the current round |

Use a **switch** statement to **check for valid input**. 

### Movement Rules:
- The robot may **not leave the arena** (later on: wrap-around)
- The robot may **not move into a wall (`#`)**
- Invalid moves are ignored

---

## 🔄 Round Gameplay

During one round:

1. Print the arena
2. Show rounds survived
3. Ask the player for a move
4. Move the robot
5. Move all enemies
6. Check for collisions
7. Increase round counter

The round ends when:
- The robot collides with an enemy
- The player quits (`q`)

---

## 💥 Game Over (End of Round)

At the end of a round:
- Print **Game Over**
- Print how many rounds this player survived
- Return this value as the **player’s score**

The **next player** then starts a new round with a fresh arena.

---

## 🧮 Scoring System

- **Score = number of rounds survived in that round**
- Each player contributes **exactly one score** to the scoreboard

---

## 🏆 Scoreboard (Sorting Required)

After all players have played:

- Each `ScoreEntry` contains:
  - Player name
  - Rounds survived
- Sort the array **descending by score**
- Print the sorted scoreboard

### Important Rules:
- ✅ Sorting must be implemented **manually** (e.g. bubble sort, selection sort, etc)

---

## 🧠 Mandatory Programming Concepts

Your solution **must use**:

- 2D arrays (`char[][]`)
- Objects (`Robot`, `Enemy`, `ScoreEntry`)
- Object references passed to methods
- `Scanner` for input
- A manually implemented sorting algorithm

---

## ✅ Requirements Checklist

- [ ] Round-based gameplay (one player per round)  
- [ ] Arena stored in a 2D array  
- [ ] Robot and enemies implemented as objects  
- [ ] Input read using `Scanner`  
- [ ] Movement with wall and border checks  
- [ ] Collision detection implemented  
- [ ] One score per player  
- [ ] Manual sorting of scoreboard  
- [ ] Clean, readable code  

---

## ⭐ Optional Extensions (Bonus)

- Add more enemies every X rounds (e.g. 5 rounds)
- Add more walls every Y rounds (e.g. 10 rounds)
- Enemies move towards the robot
- Difficulty levels
- Limit scoreboard to top X players

---

## ⚠️ Important Notes

- Do **not** use global variables
- Use meaningful variable and method names (naming conventions)
- Use **comments** to explain your code
- Use **indentation** to make your code more readable
- The program must compile and run without errors

---


**Good luck – and survive the arena! 🤖**
