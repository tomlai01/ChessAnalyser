package org.chessAnalyser.state;

import javafx.scene.layout.StackPane;
import org.chessAnalyser.backend.state.State;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

class StateTest extends StackPane {

    State state;

    @BeforeEach
    void setUp() {
        state = new State();
    }

    @Test
    void testGetBoard() {
        char[][] board = state.getBoard();
        assertEquals(8, board.length);
        assertEquals(8, board[0].length);
        board[0][0] = 'a';
        assertNotEquals('a', state.getBoard()[0][0]);
    }
}