package com.chess;

public class Piece {
    public enum Type {
        PAWN, KNIGHT, BISHOP, ROOK, QUEEN, KING
    }

    public enum Color {
        WHITE, BLACK
    }

    private Type type;
    private Color color;
    private boolean moved; // Tracks if piece has moved (for castling and pawn)

    public Piece(Type type, Color color) {
        this.type = type;
        this.color = color;
        this.moved = false;
    }

    public Type getType() {
        return type;
    }

    public Color getColor() {
        return color;
    }

    public boolean hasMoved() {
        return moved;
    }

    public void setMoved(boolean moved) {
        this.moved = moved;
    }

    public char getSymbol() {
        char symbol = switch (type) {
            case PAWN -> 'P';
            case KNIGHT -> 'N';
            case BISHOP -> 'B';
            case ROOK -> 'R';
            case QUEEN -> 'Q';
            case KING -> 'K';
        };
        return color == Color.WHITE ? symbol : Character.toLowerCase(symbol);
    }

    @Override
    public String toString() {
        return color + " " + type;
    }
}
