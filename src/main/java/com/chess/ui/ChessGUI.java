package com.chess.ui;

import com.chess.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class ChessGUI extends JFrame implements MouseListener {
    private ChessGame game;
    private JPanel boardPanel;
    private static final int SQUARE_SIZE = 60;
    private static final int BOARD_SIZE = 8;
    private int selectedRow = -1;
    private int selectedCol = -1;

    public ChessGUI(ChessGame game) {
        this.game = game;
        setTitle("Chess Game - Java");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setSize(SQUARE_SIZE * BOARD_SIZE + 20, SQUARE_SIZE * BOARD_SIZE + 40);
        setLocationRelativeTo(null);

        boardPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawBoard(g);
            }
        };
        boardPanel.setBackground(Color.WHITE);
        boardPanel.addMouseListener(this);
        boardPanel.setPreferredSize(new Dimension(SQUARE_SIZE * BOARD_SIZE, SQUARE_SIZE * BOARD_SIZE));

        add(boardPanel);
    }

    private void drawBoard(Graphics g) {
        Board board = game.getBoard();
        
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                int x = col * SQUARE_SIZE;
                int y = row * SQUARE_SIZE;

                // Draw alternating squares
                if ((row + col) % 2 == 0) {
                    g.setColor(new Color(240, 217, 181)); // Light
                } else {
                    g.setColor(new Color(181, 136, 99)); // Dark
                }
                g.fillRect(x, y, SQUARE_SIZE, SQUARE_SIZE);

                // Highlight selected square
                if (row == selectedRow && col == selectedCol) {
                    g.setColor(Color.YELLOW);
                    g.setStroke(new BasicStroke(3));
                    ((Graphics2D) g).setStroke(new BasicStroke(3));
                    g.drawRect(x, y, SQUARE_SIZE, SQUARE_SIZE);
                }

                // Draw pieces
                Piece piece = board.getPiece(row, col);
                if (piece != null) {
                    drawPiece(g, piece, x, y);
                }
            }
        }

        // Draw status
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.PLAIN, 12));
        String status = game.isGameOver() ? "Game Over!" : "Your Turn (White)";
        g.drawString(status, 10, SQUARE_SIZE * BOARD_SIZE + 25);
    }

    private void drawPiece(Graphics g, Piece piece, int x, int y) {
        g.setFont(new Font("Arial", Font.BOLD, 40));
        g.setColor(piece.getColor() == Piece.Color.WHITE ? Color.WHITE : Color.BLACK);

        String symbol = switch (piece.getType()) {
            case PAWN -> "♟";
            case KNIGHT -> "♞";
            case BISHOP -> "♝";
            case ROOK -> "♜";
            case QUEEN -> "♛";
            case KING -> "♚";
        };

        if (piece.getColor() == Piece.Color.WHITE) {
            symbol = switch (piece.getType()) {
                case PAWN -> "♙";
                case KNIGHT -> "♘";
                case BISHOP -> "♗";
                case ROOK -> "♖";
                case QUEEN -> "♕";
                case KING -> "♔";
            };
        }

        FontMetrics fm = g.getFontMetrics();
        int stringX = x + (SQUARE_SIZE - fm.stringWidth(symbol)) / 2;
        int stringY = y + ((SQUARE_SIZE - fm.getHeight()) / 2) + fm.getAscent();
        g.drawString(symbol, stringX, stringY);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (game.isGameOver()) {
            return;
        }

        int col = e.getX() / SQUARE_SIZE;
        int row = e.getY() / SQUARE_SIZE;

        if (selectedRow == -1) {
            // First click - select piece
            Piece piece = game.getBoard().getPiece(row, col);
            if (piece != null && piece.getColor() == Piece.Color.WHITE) {
                selectedRow = row;
                selectedCol = col;
            }
        } else {
            // Second click - make move
            if (row == selectedRow && col == selectedCol) {
                selectedRow = -1;
                selectedCol = -1;
            } else {
                game.makeMove(selectedRow, selectedCol, row, col);
                selectedRow = -1;
                selectedCol = -1;
            }
        }
        boardPanel.repaint();
    }

    @Override
    public void mousePressed(MouseEvent e) {}
    @Override
    public void mouseReleased(MouseEvent e) {}
    @Override
    public void mouseEntered(MouseEvent e) {}
    @Override
    public void mouseExited(MouseEvent e) {}
}
