package com.chess;

import java.util.ArrayList;
import java.util.List;

public class Board {
    private static final int SIZE = 8;
    private Piece[][] board;
    private Piece.Color currentPlayer;

    public Board() {
        this.board = new Piece[SIZE][SIZE];
        this.currentPlayer = Piece.Color.WHITE;
        initializeBoard();
    }

    private void initializeBoard() {
        // Place black pieces
        board[0][0] = new Piece(Piece.Type.ROOK, Piece.Color.BLACK);
        board[0][1] = new Piece(Piece.Type.KNIGHT, Piece.Color.BLACK);
        board[0][2] = new Piece(Piece.Type.BISHOP, Piece.Color.BLACK);
        board[0][3] = new Piece(Piece.Type.QUEEN, Piece.Color.BLACK);
        board[0][4] = new Piece(Piece.Type.KING, Piece.Color.BLACK);
        board[0][5] = new Piece(Piece.Type.BISHOP, Piece.Color.BLACK);
        board[0][6] = new Piece(Piece.Type.KNIGHT, Piece.Color.BLACK);
        board[0][7] = new Piece(Piece.Type.ROOK, Piece.Color.BLACK);

        for (int col = 0; col < SIZE; col++) {
            board[1][col] = new Piece(Piece.Type.PAWN, Piece.Color.BLACK);
        }

        // Place white pieces
        for (int col = 0; col < SIZE; col++) {
            board[6][col] = new Piece(Piece.Type.PAWN, Piece.Color.WHITE);
        }

        board[7][0] = new Piece(Piece.Type.ROOK, Piece.Color.WHITE);
        board[7][1] = new Piece(Piece.Type.KNIGHT, Piece.Color.WHITE);
        board[7][2] = new Piece(Piece.Type.BISHOP, Piece.Color.WHITE);
        board[7][3] = new Piece(Piece.Type.QUEEN, Piece.Color.WHITE);
        board[7][4] = new Piece(Piece.Type.KING, Piece.Color.WHITE);
        board[7][5] = new Piece(Piece.Type.BISHOP, Piece.Color.WHITE);
        board[7][6] = new Piece(Piece.Type.KNIGHT, Piece.Color.WHITE);
        board[7][7] = new Piece(Piece.Type.ROOK, Piece.Color.WHITE);
    }

    public Piece getPiece(int row, int col) {
        if (isValidPosition(row, col)) {
            return board[row][col];
        }
        return null;
    }

    public boolean isValidPosition(int row, int col) {
        return row >= 0 && row < SIZE && col >= 0 && col < SIZE;
    }

    public boolean isValidMove(Move move) {
        int fromRow = move.getFromRow();
        int fromCol = move.getFromCol();
        int toRow = move.getToRow();
        int toCol = move.getToCol();

        Piece piece = getPiece(fromRow, fromCol);
        if (piece == null || piece.getColor() != currentPlayer) {
            return false;
        }

        if (!isValidPosition(toRow, toCol)) {
            return false;
        }

        Piece targetPiece = getPiece(toRow, toCol);
        if (targetPiece != null && targetPiece.getColor() == piece.getColor()) {
            return false;
        }

        switch (piece.getType()) {
            case PAWN:
                return isValidPawnMove(piece, fromRow, fromCol, toRow, toCol);
            case KNIGHT:
                return isValidKnightMove(fromRow, fromCol, toRow, toCol);
            case BISHOP:
                return isValidBishopMove(fromRow, fromCol, toRow, toCol);
            case ROOK:
                return isValidRookMove(fromRow, fromCol, toRow, toCol);
            case QUEEN:
                return isValidQueenMove(fromRow, fromCol, toRow, toCol);
            case KING:
                return isValidKingMove(fromRow, fromCol, toRow, toCol);
        }
        return false;
    }

    private boolean isValidPawnMove(Piece pawn, int fromRow, int fromCol, int toRow, int toCol) {
        int direction = pawn.getColor() == Piece.Color.WHITE ? -1 : 1;
        int startRow = pawn.getColor() == Piece.Color.WHITE ? 6 : 1;

        // Move forward one square
        if (fromCol == toCol && toRow == fromRow + direction && getPiece(toRow, toCol) == null) {
            return true;
        }

        // Move forward two squares from starting position
        if (fromRow == startRow && fromCol == toCol && toRow == fromRow + 2 * direction &&
            getPiece(fromRow + direction, fromCol) == null && getPiece(toRow, toCol) == null) {
            return true;
        }

        // Capture diagonally
        if (Math.abs(fromCol - toCol) == 1 && toRow == fromRow + direction) {
            Piece target = getPiece(toRow, toCol);
            return target != null && target.getColor() != pawn.getColor();
        }

        return false;
    }

    private boolean isValidKnightMove(int fromRow, int fromCol, int toRow, int toCol) {
        int rowDiff = Math.abs(fromRow - toRow);
        int colDiff = Math.abs(fromCol - toCol);
        return (rowDiff == 2 && colDiff == 1) || (rowDiff == 1 && colDiff == 2);
    }

    private boolean isValidBishopMove(int fromRow, int fromCol, int toRow, int toCol) {
        if (Math.abs(fromRow - toRow) != Math.abs(fromCol - toCol)) {
            return false;
        }
        return isPathClear(fromRow, fromCol, toRow, toCol);
    }

    private boolean isValidRookMove(int fromRow, int fromCol, int toRow, int toCol) {
        if (fromRow != toRow && fromCol != toCol) {
            return false;
        }
        return isPathClear(fromRow, fromCol, toRow, toCol);
    }

    private boolean isValidQueenMove(int fromRow, int fromCol, int toRow, int toCol) {
        if (fromRow == toRow || fromCol == toCol || 
            Math.abs(fromRow - toRow) == Math.abs(fromCol - toCol)) {
            return isPathClear(fromRow, fromCol, toRow, toCol);
        }
        return false;
    }

    private boolean isValidKingMove(int fromRow, int fromCol, int toRow, int toCol) {
        return Math.abs(fromRow - toRow) <= 1 && Math.abs(fromCol - toCol) <= 1;
    }

    private boolean isPathClear(int fromRow, int fromCol, int toRow, int toCol) {
        int rowStep = Integer.compare(toRow, fromRow);
        int colStep = Integer.compare(toCol, fromCol);

        int currentRow = fromRow + rowStep;
        int currentCol = fromCol + colStep;

        while (currentRow != toRow || currentCol != toCol) {
            if (getPiece(currentRow, currentCol) != null) {
                return false;
            }
            currentRow += rowStep;
            currentCol += colStep;
        }
        return true;
    }

    public void makeMove(Move move) {
        Piece piece = getPiece(move.getFromRow(), move.getFromCol());
        Piece captured = getPiece(move.getToRow(), move.getToCol());
        
        move.setCapturedPiece(captured);
        piece.setMoved(true);

        board[move.getToRow()][move.getToCol()] = piece;
        board[move.getFromRow()][move.getFromCol()] = null;

        currentPlayer = currentPlayer == Piece.Color.WHITE ? Piece.Color.BLACK : Piece.Color.WHITE;
    }

    public void undoMove(Move move) {
        Piece piece = getPiece(move.getToRow(), move.getToCol());
        
        board[move.getFromRow()][move.getFromCol()] = piece;
        board[move.getToRow()][move.getToCol()] = move.getCapturedPiece();
        
        currentPlayer = currentPlayer == Piece.Color.WHITE ? Piece.Color.BLACK : Piece.Color.WHITE;
    }

    public List<Move> getAllLegalMoves(Piece.Color color) {
        List<Move> moves = new ArrayList<>();
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                Piece piece = getPiece(row, col);
                if (piece != null && piece.getColor() == color) {
                    for (int toRow = 0; toRow < SIZE; toRow++) {
                        for (int toCol = 0; toCol < SIZE; toCol++) {
                            Move move = new Move(row, col, toRow, toCol);
                            if (isValidMove(move)) {
                                moves.add(move);
                            }
                        }
                    }
                }
            }
        }
        return moves;
    }

    public boolean isInCheck(Piece.Color color) {
        // Find king
        int kingRow = -1, kingCol = -1;
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                Piece piece = getPiece(row, col);
                if (piece != null && piece.getType() == Piece.Type.KING && piece.getColor() == color) {
                    kingRow = row;
                    kingCol = col;
                    break;
                }
            }
        }

        // Check if any opponent piece can attack the king
        Piece.Color opponent = color == Piece.Color.WHITE ? Piece.Color.BLACK : Piece.Color.WHITE;
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                Piece piece = getPiece(row, col);
                if (piece != null && piece.getColor() == opponent) {
                    Move attackMove = new Move(row, col, kingRow, kingCol);
                    if (isValidMove(attackMove)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean isCheckmate(Piece.Color color) {
        return isInCheck(color) && getAllLegalMoves(color).isEmpty();
    }

    public boolean isStalemate(Piece.Color color) {
        return !isInCheck(color) && getAllLegalMoves(color).isEmpty();
    }

    public Piece[][] getBoardState() {
        return board;
    }

    public Piece.Color getCurrentPlayer() {
        return currentPlayer;
    }
}
