package org.chessAnalyser.backend.stateEvaluator;

import org.chessAnalyser.backend.state.State;

public class PieceValueEvaluator {

    public static final int PAWN_VALUE = 100;
    public static final int KNIGHT_VALUE = 300;
    public static final int BISHOP_VALUE = 325;
    public static final int ROOK_VALUE = 500;
    public static final int QUEEN_VALUE = 900;
    public static final int KING_VALUE = 20000;

    private static int getPieceValue(char piece) {
        return switch (piece) {
            case 'P' -> PAWN_VALUE;
            case 'p' -> -PAWN_VALUE;
            case 'N' -> KNIGHT_VALUE;
            case 'n' -> -KNIGHT_VALUE;
            case 'B' -> BISHOP_VALUE;
            case 'b' -> -BISHOP_VALUE;
            case 'R' -> ROOK_VALUE;
            case 'r' -> -ROOK_VALUE;
            case 'Q' -> QUEEN_VALUE;
            case 'q' -> -QUEEN_VALUE;
            case 'K' -> KING_VALUE;
            case 'k' -> -KING_VALUE;
            default -> 0;
        };
    }

    public static int evaluate(State state) {
        int value = 0;
        char[][] board = state.getBoard();
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                value += getPieceValue(board[row][col]);
            }
        }
        return value;
    }
}
