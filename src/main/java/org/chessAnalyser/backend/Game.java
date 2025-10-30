package org.chessAnalyser.backend;

import org.chessAnalyser.backend.player.Player;
import org.chessAnalyser.backend.state.State;

import java.util.ArrayList;
import java.util.List;

import static org.chessAnalyser.backend.state.MoveHandler.getNextMoves;
import static org.chessAnalyser.backend.state.MoveHandler.isKingInCheck;

public class Game {
    State state;
    Player whitePlayer;
    Player blackPlayer;

    public int start(){
        while (!isEnd()) {
            // white play
            play(whitePlayer);
            // black play
            play(blackPlayer);
        }
        if (isKingInCheck(state, false)) {
            return state.isWhiteTurn() ? 1 : -1;
        } else {
            return 0;
        }
    }

    private void play(Player player) {
        List<int[]> legalNextMoves = getNextMoves(state);
        int[] move = player.play();
        if (legalNextMoves.stream().noneMatch(m -> m[0] == move[0] && m[1] == move[1] && m[2] == move[2] && m[3] == move[3])) {
            throw new IllegalArgumentException("Invalid move");
        }
        state.applyMove(move[0], move[1], move[2], move[3]);
    }

    boolean isEnd(){
        return getNextMoves(state).isEmpty();
    }

}
