package org.chessAnalyser.backend.state;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents the state of a chess game.
 */


public class State {

    char[][] board;
    boolean isWhiteTurn;
    String castlingRights;
    int enPassantCol;
    private int halfMoveClock;
    private int fullMoveNumber;

    public State() {
        this.board = getStartingPosition();
        this.isWhiteTurn = true;
        this.castlingRights = "KQkq";
        this.enPassantCol = -1;
        this.halfMoveClock = 0;
        this.fullMoveNumber = 0;
    }

    private char[][] getStartingPosition() {
        return new  char[][]{
                {'r', 'n', 'b', 'q', 'k', 'b', 'n', 'r'},
                {'p', 'p', 'p', 'p', 'p', 'p', 'p', 'p'},
                {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
                {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
                {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
                {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
                {'P', 'P', 'P', 'P', 'P', 'P', 'P', 'P'},
                {'R', 'N', 'B', 'Q', 'K', 'B', 'N', 'R'}
        };
    }


    /**
     * Give all possible next states.
     * @return a list of all possible next states
     */
    public List<State> neighbors() {
        List<State> nextStates = new ArrayList<>();
        // Loop through all squares on the board
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                char piece = board[row][col];
                // board[row][col] = contains a playable piece ?
                if (piece != ' ' && (Character.isUpperCase(piece) == isWhiteTurn)) {
                    // Get all possible moves for this piece
                    List<int[]> moves = MoveHandler.getCandidatesMoves(this);
                    // Apply each move to create a new state
                    for (int[] move : moves) {
                        State newState = new State(this); // Copy current state
                        newState.applyMove(move[0], move[1], move[2], move[3]); // apply the move
                        nextStates.add(newState);
                    }
                }
            }
        }
        return nextStates;
    }

    /**
     * get move as a string
     * @param fromRow
     * @param fromCol
     * @param toRow
     * @param toCol
     * @return move as a string
     */
    String convertToMove(int fromRow, int fromCol, int toRow, int toCol) {
        return "" + (char) ('a' + fromCol) + (1 + fromRow) + (char) ('a' + toCol) + (1 + toRow);
    }

    /**
     * Apply a move to the board.
     * @param move the move to apply
     */
    public void applyMove(int fromRow, int fromCol, int toRow, int toCol) {
        char piece = board[fromRow][fromCol];
        char capturedPiece = board[toRow][toCol];
        // update board
        board[fromRow][fromCol] = ' ';
        board[toRow][toCol] = piece;
        if ((piece == 'P' || piece ==  'p') && capturedPiece == ' ' && fromCol != toCol) {
            board[fromRow ][toCol] = ' ';
        }
        if (piece == 'P' && toRow == 0) {
            board[toRow][toCol] = 'Q';
        }
        if (piece == 'p' && toRow == 7) {
            board[toRow][toCol] = 'q';
        }
        // update castling rights
        if (piece == 'K') {
            castlingRights = castlingRights.replace("K", "");
            castlingRights = castlingRights.replace("Q", "");
        }
        if (piece == 'k') {
            castlingRights = castlingRights.replace("k", "");
            castlingRights = castlingRights.replace("q", "");
        }
        if (fromRow == 0 && fromCol == 0) {
            castlingRights = castlingRights.replace("Q", "");
        }
        if (fromRow == 0 && fromCol == 7) {
            castlingRights = castlingRights.replace("K", "");
        }
        if (fromRow == 7 && fromCol == 0) {
            castlingRights = castlingRights.replace("q", "");
        }
        if (fromRow == 7 && fromCol == 7) {
            castlingRights = castlingRights.replace("k", "");
        }
        // update en passant
        if (piece == 'P' && fromRow == 6 && toRow == 4) {
            enPassantCol = fromCol;
        } else if (piece == 'p' && fromRow == 1 && toRow == 3) {
            enPassantCol = fromCol;
        } else {
            enPassantCol = -1;
        }
        // update half move clock
        if (capturedPiece != ' ' || Character.toLowerCase(piece) == 'p') {
            halfMoveClock = 0;
        } else {
            halfMoveClock++;
        }
        // update full move number
        if (!isWhiteTurn) {
            fullMoveNumber++;
        }
        // update player to move
        isWhiteTurn = !isWhiteTurn;
    }

    /**
     * Getters
     * @return the current state of the board
     */
    public char[][] getBoard() {
        char[][] copy = new char[8][8];
        for (int i = 0; i < 8; i++) {
            System.arraycopy(board[i], 0, copy[i], 0, 8);
        }
        return copy;
    }
    public boolean isWhiteTurn() {return isWhiteTurn;}
    public String getCastlingRights() {return castlingRights;}
    public int getEnPassantCol() {return enPassantCol;}
    public int getHalfMoveClock() {return halfMoveClock;}
    public int getFullMoveNumber() {return fullMoveNumber;}

    /**
     * Copy constructor to create a new state from an existing one.
     * @param other the state to copy
     */
    public State(State other) {
        this.board = new char[8][8];
        for (int i = 0; i < 8; i++) {
            System.arraycopy(other.board[i], 0, this.board[i], 0, 8);
        }
        this.isWhiteTurn = other.isWhiteTurn;
        this.castlingRights = other.castlingRights;
        this.enPassantCol = other.enPassantCol;
        this.halfMoveClock = other.halfMoveClock;
        this.fullMoveNumber = other.fullMoveNumber;
    }

}
