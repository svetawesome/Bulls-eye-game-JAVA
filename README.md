# Bulls Eye Game (Java)

A Java implementation of the classic 4-digit Bulls and Cows ("Bulls Eye") number-guessing game using Swing `JOptionPane` dialogs.

## Highlights
- **Game Logic (`src/GameLogic.java`):** Generates a secret 4-digit number with unique digits, evaluates guesses (`bulls` for exact position, `hits` for right digit in wrong position), tracks guess history, and resets game state on replay.
- **Interactive Dialog UI (`src/Main.java`):** Runs the game loop via `JOptionPane` dialogs with full input validation (4 unique numeric digits) and replay prompts.

## How to Run
Requires **Java JDK 8+**. Compile and run `src/Main.java` from an IDE or terminal:
```bash
javac src/*.java
java -cp src Main
