package org.chessAnalyser.backend;

import org.chessAnalyser.AppController;
import org.chessAnalyser.backend.state.StateController;

import java.util.ArrayList;
import java.util.List;

public class BackendController {
    AppController appController;
    StateController stateController;

    public BackendController(AppController appController) {
        this.appController = appController;
        this.stateController = new StateController();
    }

    public char[][] getBoard() {
        return stateController.getBoard();
    }

    public List<int[]> getPieceMoves(int row, int col) {
        List<int[]> pieceMoves = new ArrayList<int[]>();
        List<int[]> allMoves = stateController.getNextMoves();
        for (int[] move : allMoves) {
            if (move[0] == row && move[1] == col) {
                pieceMoves.add(new int[]{move[2], move[3]});
            }
        }
        return pieceMoves;
    }

    public void move(int fromRow, int fromCol, int toRow, int toCol) {
        stateController.move(fromRow, fromCol, toRow, toCol);
    }

    public boolean isWhiteTurn() {
        return stateController.isWhiteTurn();
    }
}
