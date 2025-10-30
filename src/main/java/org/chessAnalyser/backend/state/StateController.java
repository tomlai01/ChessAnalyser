package org.chessAnalyser.backend.state;

import java.util.List;

public class StateController {
    State state;

    public StateController() {
        this.state = new State();
    }

    public char[][] getBoard() {
        return state.getBoard();
    }

    public boolean isWhiteTurn() {
        return state.isWhiteTurn();
    }

    public List<int[]> getNextMoves() {
        return MoveHandler.getNextMoves(state);
    }

    public void move(int fromRow, int fromCol, int toRow, int toCol) {
        if (getNextMoves().stream().noneMatch(move -> move[0] == fromRow && move[1] == fromCol && move[2] == toRow && move[3] == toCol)) {
            throw new IllegalArgumentException("Invalid move");
        }
        state.applyMove(fromRow, fromCol, toRow, toCol);
    }
}
