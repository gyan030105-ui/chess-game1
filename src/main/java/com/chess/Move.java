package com.chess;

public class Move {
    private int fromRow;
    private int fromCol;
    private int toRow;
    private int toCol;
    private Piece capturedPiece;
    private Piece promotedPiece; // For pawn promotion

    public Move(int fromRow, int fromCol, int toRow, int toCol) {
        this.fromRow = fromRow;
        this.fromCol = fromCol;
        this.toRow = toRow;
        this.toCol = toCol;
        this.capturedPiece = null;
        this.promotedPiece = null;
    }

    public int getFromRow() { return fromRow; }
    public int getFromCol() { return fromCol; }
    public int getToRow() { return toRow; }
    public int getToCol() { return toCol; }
    public Piece getCapturedPiece() { return capturedPiece; }
    public void setCapturedPiece(Piece piece) { this.capturedPiece = piece; }
    public Piece getPromotedPiece() { return promotedPiece; }
    public void setPromotedPiece(Piece piece) { this.promotedPiece = piece; }

    @Override
    public String toString() {
        return String.format("Move from (%d,%d) to (%d,%d)", fromRow, fromCol, toRow, toCol);
    }
}
