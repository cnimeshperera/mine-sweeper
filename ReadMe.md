# Minesweeper CLI (Java 17)

A simple **command-line Minesweeper game** written in Java 17.  
You choose the grid size and number of mines, then reveal cells until you win or hit a mine.

---

## 🚀 How to Run

### 1. Install requirements
- Java 17 or newer
- Maven 3.6+

### 2. Clone this project
```
git clone https://github.com/cnimeshperera/mine-sweeper.git
cd minesweeper
```

### 3. Compile and run
```
mvn clean compile exec:java
```

### 4. Run tests (optional)
```
mvn test
```

### 5. Code Structure
```
src/
 ├── main/java/edu/u3/gic/minesweeper
 │    ├── MineSweeper.java    # Main class - starts the game and handles user input
 │    ├── Board.java          # Core game logic - mine placement, revealing cells, win/lose check
 │    ├── BoardPrinter.java   # Handles displaying the board in the console
 │    ├── Cell.java           # Represents a single square on the board
 │    ├── GameStatus.java     # Enum for game state (IN_PROGRESS, WON, LOST)
 │    └── InputParser.java    # Parses coordinates like "A1" into row/column indexes
 └── test/java/edu/u3/gic/minesweeper
      └── BoardTest.java      # Unit tests for the board logic
```

### 6. 📝 How It Works

#### Game Setup

- User chooses **board size** and **number of mines**.
- Mines are placed randomly (up to **35%** of cells).
- Numbers indicate how many mines are in the **surrounding 8 squares**.

#### Gameplay Loop

1. Player selects a cell (e.g., `B3`).
2. If it’s a **mine** → **Game Over**.
3. If it’s **empty** → automatically reveals connected empty cells.
4. If **all safe cells** are revealed → **You Win**.

#### Ending

- Game ends with either **WON** or **LOST** status.