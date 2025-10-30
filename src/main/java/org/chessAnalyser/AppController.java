package org.chessAnalyser;

import org.chessAnalyser.backend.BackendController;
import org.chessAnalyser.GUI.GUIController;

import java.util.List;

public class AppController {

    BackendController backendController;
    GUIController guiController;

    AppController() {
        backendController = new BackendController(this);
        guiController = new GUIController(this);
    }

    void startGame() {
        guiController.launch(guiController.getClass());
    }

    public char[][] getBoard() {
        return backendController.getBoard();
    }

    public List<int[]> getPieceMoves(int row, int col) {
        return backendController.getPieceMoves(row, col);
    }

    public void move(int fromRow, int fromCol, int toRow, int toCol) {
        backendController.move(fromRow, fromCol, toRow, toCol);
    }

    public boolean isWhiteTurn() {
        return backendController.isWhiteTurn();
    }
}
