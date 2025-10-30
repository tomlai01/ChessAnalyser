package org.chessAnalyser.GUI;

import javafx.geometry.Pos;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.input.MouseEvent;

import java.util.Arrays;
import java.util.List;

import static org.chessAnalyser.util.Constants.*;

public class ChessBoard extends GridPane {
    GUIController controller;
    private ChessPiece selectedPiece;
    private double mouseX, mouseY;

    public ChessBoard(GUIController controller) {
        this.controller = controller;
        setAlignment(Pos.CENTER);
        initializeBoard();
        updateBoard();
        setOnMousePressed(this::handleMousePressed);
    }

    private void initializeBoard() {
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Rectangle tile = new Rectangle(TILE_SIZE, TILE_SIZE);
                tile.setFill((row + col) % 2 == 0 ? Color.WHITE : Color.GRAY);
                add(tile, col, row);
                tile.toBack();
            }
        }
    }

    private void updateBoard() {
        getChildren().removeIf(node -> node instanceof ChessPiece);
        getChildren().removeIf(node -> node instanceof Shadow);
        char[][] board = controller.getBoard();
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                if (board[row][col] != ' ') {
                    boolean color = Character.isUpperCase(board[row][col]) ? WHITE : BLACK;
                    ChessPiece piece = new ChessPiece(board[row][col], color);
                    System.out.println("Adding piece: " + board[row][col] + " at " + row + ", " + col);
                    add(piece, col, row);
                }
            }
        }
    }

    private void handleMousePressed(MouseEvent event) {
        // Clear previous highlights
        getChildren().removeIf(node -> node instanceof Shadow);
        // get the row and column of the clicked tile
        int clickCol = (int) event.getX() / TILE_SIZE;
        int clickRow = (int) event.getY() / TILE_SIZE;
        char clickedSquare = controller.getBoard()[clickRow][clickCol];
        System.out.println("Mouse clicked at: " + clickRow + ", " + clickCol);
        if (selectedPiece != null) {
            tryToMovePiece(clickedSquare, clickRow, clickCol);
        } else {
            selectPiece(clickedSquare, clickRow, clickCol);
        }
        System.out.println("selected Piece: " + selectedPiece);
    }

    void tryToMovePiece(char clickedSquare,int clickRow, int clickCol) {
        if ((controller.isWhiteTurn() && Character.isUpperCase(clickedSquare))
                || (!controller.isWhiteTurn() && Character.isLowerCase(clickedSquare))) {
            selectPiece(clickedSquare, clickRow, clickCol);
        } else {
            int pieceRow = (int) selectedPiece.getLayoutY() / TILE_SIZE;
            int pieceCol = (int) selectedPiece.getLayoutX() / TILE_SIZE;
            List<int[]> pieceMoves = controller.getPieceMoves(pieceRow, pieceCol);
            // Check if the clicked tile is a valid move for the selected piece
            if (pieceMoves.stream().anyMatch(move -> Arrays.equals(move, new int[]{clickRow, clickCol}))) {
                movePiece(pieceRow, pieceCol, clickRow, clickCol);
            }
            selectedPiece = null;
        }
    }

    void selectPiece(char clickedSquare, int clickRow, int clickCol) {
        // Select a piece if the clicked tile contains a piece
        if ((controller.isWhiteTurn() && Character.isUpperCase(clickedSquare))
                || (!controller.isWhiteTurn() && Character.isLowerCase(clickedSquare))) {
            selectedPiece = getChildren().stream().filter(node -> node instanceof ChessPiece)
                    .map(node -> (ChessPiece) node)
                    .filter(piece -> clickRow == (int) piece.getLayoutY() / TILE_SIZE
                            && clickCol == (int) piece.getLayoutX() / TILE_SIZE)
                    .findFirst().orElseThrow();
            highlightPossibleMoves(selectedPiece);
        } else {
            selectedPiece = null;
        }
    }

    void movePiece(int fromRow, int fromCol, int toRow, int toCol) {
        controller.move(fromRow, fromCol, toRow, toCol);
        updateBoard();
    }

    private void highlightPossibleMoves(ChessPiece piece) {
        System.out.println("Highlighting possible moves for: " + piece.getType());
        // Get possible moves for the selected piece

        int row = (int) piece.getLayoutY() / TILE_SIZE;
        int col = (int) piece.getLayoutX() / TILE_SIZE;
        System.out.println(row+", "+col);
        List<int[]> pieceMoves = controller.getPieceMoves(row, col);

        // Highlight each possible move
        for (int[] move : pieceMoves) {
            System.out.println(Arrays.toString(move));
            int targetRow = move[0];
            int targetCol = move[1];
            Shadow shadow = new Shadow();
            add(shadow, targetCol, targetRow);
        }
    }
}
