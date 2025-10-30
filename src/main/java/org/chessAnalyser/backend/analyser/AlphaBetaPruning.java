package org.chessAnalyser.backend.analyser;

import org.chessAnalyser.backend.state.State;

public class AlphaBetaPruning {

//    public static int AlphaBeta(State state) {
//        if (board.isGameOver() || isTimeUp()) {
//            return evaluateBoard(board);
//        }
//
//        if (maximizingPlayer) {
//            int maxEval = Integer.MIN_VALUE;
//            for (Move move : board.getLegalMoves()) {
//                board.makeMove(move);
//                int eval = alphaBeta(board, depth - 1, alpha, beta, false);
//                board.undoMove(move);
//
//                maxEval = Math.max(maxEval, eval);
//                alpha = Math.max(alpha, eval);
//                if (beta <= alpha) break; // Pruning
//            }
//            return maxEval;
//        } else {
//            int minEval = Integer.MAX_VALUE;
//            for (Move move : board.getLegalMoves()) {
//                board.makeMove(move);
//                int eval = alphaBeta(board, depth - 1, alpha, beta, true);
//                board.undoMove(move);
//
//                minEval = Math.min(minEval, eval);
//                beta = Math.min(beta, eval);
//                if (beta <= alpha) break; // Pruning
//            }
//            return minEval;
//        }
//    }

//    public static int[] getBestMove(State state) {
//
//    }
//
//    private static boolean isTimeUp() {
//        return (System.currentTimeMillis() - startTime) >= TIME_LIMIT;
//    }

    
}
