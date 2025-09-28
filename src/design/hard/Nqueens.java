package design.hard;
import java.util.*;

public class Nqueens {
    // Solves the N-Queens problem and returns all solutions
    public static List<List<String>> solveNQueens(int n) {
        List<List<String>> solutions = new ArrayList<>();
        int[] board = new int[n]; // board[i] = column of queen in row i
        placeQueen(solutions, board, 0, n);
        return solutions;
    }
    private static void placeQueen(List<List<String>> solutions, int[] board, int row, int n) {
        if (row == n) {
            solutions.add(generateBoard(board, n));
            return;
        }
        for (int col = 0; col < n; col++) {
            if (isSafe(board, row, col)) {
                board[row] = col;
                placeQueen(solutions, board, row + 1, n);
            }
        }
    }
    private static boolean isSafe(int[] board, int row, int col) {
        for (int i = 0; i < row; i++) {
            // check column conflict
            if (board[i] == col) return false;
            // check diagonals
            if (Math.abs(board[i] - col) == row - i) return false;
        }
        return true;
    }
    private static List<String> generateBoard(int[] board, int n) {
        List<String> res = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            char[] row = new char[n];
            Arrays.fill(row, '.');
            row[board[i]] = 'Q';
            res.add(new String(row));
        }
        return res;
    }
    public static void main(String[] args) {
        int n = 6;
        List<List<String>> solutions = solveNQueens(n);
        System.out.println("Total solutions: " + solutions.size());
        for (List<String> sol : solutions) {
            for (String row : sol) System.out.println(row);
            System.out.println();
        }
    }

}
