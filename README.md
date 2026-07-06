# Chess Game - Java Implementation

A complete chess game implementation in Java with an AI opponent.

## Features
- Full chess rules implementation
- AI opponent using minimax algorithm
- GUI-based interface
- Move validation
- Check/Checkmate detection
- Castling and En Passant support

## Project Structure
```
src/
├── main/
│   └── java/
│       └── com/chess/
│           ├── ChessGame.java
│           ├── Board.java
│           ├── Piece.java
│           ├── Move.java
│           ├── AI.java
│           └── ui/
│               └── ChessGUI.java
```

## How to Run
```bash
javac -d bin src/main/java/com/chess/*.java src/main/java/com/chess/ui/*.java
java -cp bin com.chess.ChessGame
```

## How to Play
- Click on a piece to select it
- Click on a destination square to move
- AI opponent will respond automatically
- Game ends when checkmate or stalemate occurs
