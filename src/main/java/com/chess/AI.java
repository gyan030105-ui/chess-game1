package com.chess;

import java.util.List;
import java.util.Random;

public class AI {
    private Board board;
    private static final int MAX_DEPTH = 4;
    private Random random;

    public AI(Board board) {
        this.board = board;
        this.random = new Random();
    }

    public Move getBestMove() {
        List<Move> legalMoves = board.getAllLegalMoves(Piece.Color.BLACK);
        if (legalMoves.isEmpty()) {
            return null;
        }

        Move bestMove = legalMoves.get(0);
        int bestScore = Integer.MIN_VALUE;

        for (Move move : legalMoves) {
            board.makeMove(move);
            int score = minimax(MAX_DEPTH - 1, Integer.MIN_VALUE, Integer.MAX_VALUE, true);
            board.undoMove(move);

            if (score > bestScore) {
                bestScore = score;
                bestMove = move;
            }
        }

        return bestMove;
    }

    private int minimax(int depth, int alpha, int beta, boolean isMaximizing) {
        if (depth == 0) {
            return evaluateBoard();
        }

        List<Move> legalMoves = board.getAllLegalMoves(
            isMaximizing ? Piece.Color.BLACK : Piece.Color.WHITE
        );

        if (legalMoves.isEmpty()) {
            if (board.isInCheck(isMaximizing ? Piece.Color.BLACK : Piece.Color.WHITE)) {
                return isMaximizing ? -10000 : 10000;
            }
            return 0; // Stalemate
        }

        if (isMaximizing) {
            int maxEval = Integer.MIN_VALUE;
            for (Move move : legalMoves) {
                board.makeMove(move);
                int eval = minimax(depth - 1, alpha, beta, false);
                board.undoMove(move);
                maxEval = Math.max(maxEval, eval);
                alpha = Math.max(alpha, eval);
                if (beta <= alpha) break;
            }
            return maxEval;
        } else {
            int minEval = Integer.MAX_VALUE;
            for (Move move : legalMoves) {
                board.makeMove(move);
                int eval = minimax(depth - 1, alpha, beta, true);
                board.undoMove(move);
                minEval = Math.min(minEval, eval);
                beta = Math.min(beta, eval);
                if (beta <= alpha) break;
            }
            return minEval;
        }
    }

    private int evaluateBoard() {
        int score = 0;
        Piece[][] boardState = board.getBoardState();

        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Piece piece = boardState[row][col];
                if (piece != null) {
                    int value = getPieceValue(piece.getType());
                    if (piece.getColor() == Piece.Color.BLACK) {
                        score += value;
                    } else {
                        score -= value;
                    }
                }
            }
        }

        // Bonus for king safety
        if (board.isInCheck(Piece.Color.BLACK)) score -= 50;
        if (board.isInCheck(Piece.Color.WHITE)) score += 50;

        return score;
    }

    private int getPieceValue(Piece.Type type) {
        return switch (type) {
            case PAWN -> 1;
            case KNIGHT -> 3;
            case BISHOP -> 3;
            case ROOK -> 5;
            case QUEEN -> 9;
            case KING -> 1000;
        };
    }
}
