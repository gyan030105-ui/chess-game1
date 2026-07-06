package com.chess;

import com.chess.ui.ChessGUI;

public class ChessGame {
    private Board board;
    private AI ai;
    private boolean isPlayerWhite;
    private boolean gameOver;

    public ChessGame() {
        this.board = new Board();
        this.ai = new AI(board);
        this.isPlayerWhite = true;
        this.gameOver = false;
    }

    public static void main(String[] args) {
        ChessGame game = new ChessGame();
        ChessGUI gui = new ChessGUI(game);
        gui.setVisible(true);
    }

    public Board getBoard() {
        return board;
    }

    public void makeMove(int fromRow, int fromCol, int toRow, int toCol) {
        if (!gameOver && isPlayerWhite) {
            Move move = new Move(fromRow, fromCol, toRow, toCol);
            if (board.isValidMove(move)) {
                board.makeMove(move);
                
                if (board.isCheckmate(!isPlayerWhite)) {
                    gameOver = true;
                    System.out.println("Checkmate! Player wins!");
                } else if (board.isStalemate(!isPlayerWhite)) {
                    gameOver = true;
                    System.out.println("Stalemate!");
                } else {
                    // AI's turn
                    makeAIMove();
                }
            }
        }
    }

    private void makeAIMove() {
        Move aiMove = ai.getBestMove();
        if (aiMove != null) {
            board.makeMove(aiMove);
            
            if (board.isCheckmate(isPlayerWhite)) {
                gameOver = true;
                System.out.println("Checkmate! AI wins!");
            } else if (board.isStalemate(isPlayerWhite)) {
                gameOver = true;
                System.out.println("Stalemate!");
            }
        }
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public boolean isPlayerTurn() {
        return isPlayerWhite;
    }
}
