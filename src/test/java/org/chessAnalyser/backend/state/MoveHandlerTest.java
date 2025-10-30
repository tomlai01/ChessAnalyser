package org.chessAnalyser.backend.state;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MoveHandlerTest {

    State state;

    @BeforeEach
    void setUp() {
        state = new State();
    }

    @Test
    void getCandidatesMoves() {
    }

    @Test
    void getPieceMoves() {
    }

    @Test
    void getPawnMoves() {
    }

    @Test
    void getSlidingMoves() {
    }

    @Test
    void getJumpingMoves() {
    }

    @Test
    void areAttacked() {
    }

    @Test
    void isOpponentKingInCheck() {
        MoveHandler.isKingInCheck(state, true);
    }

    @Test
    void isValidMove() {
    }
}