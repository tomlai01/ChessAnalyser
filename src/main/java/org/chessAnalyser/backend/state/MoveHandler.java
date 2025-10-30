package org.chessAnalyser.backend.state;

import java.util.*;

public class MoveHandler {

    static int[][] bishopDirections = {{1, 1}, {-1, -1}, {1, -1}, {-1, 1}};
    static int[][] knightDirections = {{2, 1}, {2, -1}, {-2, 1}, {-2, -1}, {1, 2}, {1, -2}, {-1, 2}, {-1, -2}};
    static int[][] rookDirections = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    static int[][] royaltyDirections = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}, {1, 1}, {-1, -1}, {1, -1}, {-1, 1}};

    public static List<int[]> getNextMoves(State state) {
        List<int[]> moves = new ArrayList<>();
        List<int[]> candidateMoves = getCandidatesMoves(state);
        // check for each move if it puts the king in check
        for (int[] move : candidateMoves) {
            State nextState = new State(state); // Copy current state
            nextState.applyMove(move[0], move[1], move[2], move[3]); // apply the move
            // add the move to the list if the king is not in check
            if (!isKingInCheck(nextState, true)) {
                moves.add(move);
            }
        }
        return moves;
    }

    static List<int[]> getCandidatesMoves(State state) {
        List<int[]> moves = new ArrayList<>();
        // Loop through all squares on the board
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                // board[row][col] = contains a playable piece ?
                if (state.board[row][col] != ' ' && Character.isUpperCase(state.board[row][col]) == state.isWhiteTurn) {
                    List<int[]> pieceMoves = getPieceMoves(state ,row, col); // Get all possible moves for this piece
                    moves.addAll(pieceMoves); // Add all possible moves to the list
                }
            }
        }
        return moves;
    }

    public static List<int[]> getPieceMoves(State state, int row, int col) {
        List<int[]> moves = new ArrayList<>();
        char piece = state.board[row][col];
        switch (Character.toLowerCase(piece)) {
            case 'p': // Pawn
                moves.addAll(getPawnMoves(state, row, col));
                break;
            case 'b': // Bishop
                moves.addAll(getSlidingMoves(state, row, col, bishopDirections));
                break;
            case 'n': // Knight
                moves.addAll(getJumpingMoves(state, row, col, knightDirections));
                break;
            case 'r': // Rook
                moves.addAll(getSlidingMoves(state, row, col, rookDirections));
                break;
            case 'q': // Queen
                moves.addAll(getSlidingMoves(state, row, col, royaltyDirections));
                break;
            case 'k': // King
                moves.addAll(getJumpingMoves(state, row, col, royaltyDirections));
                // Castling
                if (state.isWhiteTurn) {
                    // King side
                    if (state.castlingRights.contains("K") && state.board[7][5] == ' ' && state.board[7][6] == ' '
                            && areAttacked(moves, Arrays.asList(new int[][]{{7, 4}, {7, 5}, {7, 6}}))) {
                        moves.add(new int[]{7, 4, 7, 6});
                    }
                    // Queen side
                    if (state.castlingRights.contains("Q") && state.board[7][1] == ' ' && state.board[7][2] == ' ' && state.board[7][3] == ' '
                            && areAttacked(moves, Arrays.asList(new int[][]{{7, 2}, {7, 3}, {7, 4}}))) {
                        moves.add(new int[]{7, 4, 7, 2});
                    }
                } else {
                    // King side
                    if (state.castlingRights.contains("k") && state.board[0][5] == ' ' && state.board[0][6] == ' '
                            && areAttacked(moves, Arrays.asList(new int[][]{{0, 4}, {0, 5}, {0, 6}}))) {
                        moves.add(new int[]{0, 4, 0, 6});
                    }
                    // Queen side
                    if (state.castlingRights.contains("q") && state.board[0][1] == ' ' && state.board[0][2] == ' ' && state.board[0][3] == ' '
                            && areAttacked(moves, Arrays.asList(new int[][]{{0, 2}, {0, 3}, {0, 4}}))) {
                        moves.add(new int[]{0, 4, 0, 2});
                    }
                }
                break;
        }
        return moves;
    };

    /**
     * Give all possible moves for a pawn.
     * @param row the row of the pawn
     * @param col the column of the pawn
     * @return a list of all possible moves for the pawn
     */
    static List<int[]> getPawnMoves(State state, int row, int col) {
        List<int[]> moves = new ArrayList<>();
        int direction = Character.isUpperCase(state.board[row][col]) ? -1 : 1;
        // one square forward
        if (state.board[row + direction][col] == ' ' && isValidMove(state, row + direction, col)) {
            moves.add(new int[]{row, col, row + direction, col});
        }
        // on starting row, two squares forward
        if ((row == 1 && direction == 1) || (row == 6 && direction == -1)) {
            int newRow = row + 2 * direction;
            if (state.board[newRow][col] == ' ' && isValidMove(state, row + 2 * direction, col)) {
                moves.add(new int[]{row, col, row + 2 * direction, col});
            }
        }
        // captures
        if (col - 1 > 0) {
            // capture left
            if (state.board[row + direction][col - 1] != ' ' && isValidMove(state, row + direction, col - 1)) {
                moves.add(new int[]{row, col, row + direction, col - 1});
            }
            // en passant left
            if (state.enPassantCol == col - 1 && state.board[row][col - 1] != ' '
                    && ((row == 3 && direction == -1) || row == 4 && direction == 1)) {
                moves.add(new int[]{row, col, row + direction, col - 1});
            }
        }
        if (col + 1 < 8) {
            // capture right
            if (state.board[row + direction][col + 1] != ' ' && isValidMove(state, row + direction, col + 1)) {
                moves.add(new int[]{row, col, row + direction, col + 1});
            }
            // en passant right
            if (state.enPassantCol == col + 1 && state.board[row][col + 1] != ' '
                    && ((row == 3 && direction == -1) || row == 4 && direction == 1)) {
                moves.add(new int[]{row, col, row + direction, col + 1});
            }
        }
        return moves;
    }

    /**
     * Give all possible moves for a sliding piece.
     * @param row the row of the piece
     * @param col the column of the piece
     * @param directions the directions the piece can move in
     * @return a list of all possible moves for the piece
     */
    static List<int[]> getSlidingMoves(State state, int row, int col, int[][] directions) {
        List<int[]> moves = new ArrayList<>();
        for (int[] dir : directions) {
            int newRow = row + dir[0];
            int newCol = col + dir[1];
            while (isValidMove(state, newRow, newCol)) {
                if (state.board[newRow][newCol] != ' ') { // capture
                    moves.add(new int[]{row, col, newRow, newCol});
                    break; // stop sliding
                }
                moves.add(new int[]{row, col, newRow, newCol});
                newRow += dir[0];
                newCol += dir[1];
            }
        }
        return moves;
    }

    /**
     * Give all possible moves for a jumping piece.
     * @param row the row of the piece
     * @param col the column of the piece
     * @param directions the directions the piece can move in
     * @return a list of all possible moves for the piece
     */
    static List<int[]> getJumpingMoves(State state, int row, int col, int[][] directions) {
        List<int[]> moves = new ArrayList<>();
        for (int[] dir : directions) {
            int newRow = row + dir[0];
            int newCol = col + dir[1];
            if (isValidMove(state, newRow, newCol)) {
                moves.add(new int[]{row, col, newRow, newCol});
            }
        }
        return moves;
    }

    static boolean areAttacked(List<int[]> moves, List<int[]> positions) {
        Set<String> moveSet = new HashSet<>();
        for (int[] move : moves) {
            moveSet.add(move[2] + "," + move[3]);
        }
        for (int[] position : positions) {
            if (moveSet.contains(position[0] + "," + position[1])) {
                return true;
            }
        }
        return false;
    }

    public static boolean isKingInCheck(State state, boolean checkOpponentKing) {
        int kingRow = -1, kingCol = -1;
        // Find the king's position
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                char piece = state.board[row][col];
                if ((checkOpponentKing && ((!state.isWhiteTurn && piece == 'K') || (state.isWhiteTurn && piece == 'k'))) ||
                        (!checkOpponentKing && ((state.isWhiteTurn && piece == 'K') || (!state.isWhiteTurn && piece == 'k')))) {
                    kingRow = row;
                    kingCol = col;
                    break;
                }
            }
        }
        // Check if any opponent's move can capture the king
        List<int[]> opponentMoves = getCandidatesMoves(state);
        for (int[] move : opponentMoves) {
            if (move[2] == kingRow && move[3] == kingCol) {
                return true;
            }
        }
        return false;
    }

    /**
     * Check if a move is valid.
     * Move is valid if row and col are within board bounds and board[row][col] contains empty or enemy piece.
     * @param state
     * @param row
     * @param col
     * @return
     */
    static boolean isValidMove(State state, int row, int col) {
        return row >= 0 && row < 8 && col >= 0 && col < 8 && // within board bounds
                (state.board[row][col] == ' ' || Character.isUpperCase(state.board[row][col]) != state.isWhiteTurn); // empty or enemy piece
    }
}
