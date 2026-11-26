import java.util.ArrayList;
import java.util.Random;
public class Board {
    private int rows = 4;
    private int cols = 3;
    private char[][] grid;

    public Board() {
        this(true);   // Delegate to the constructor that initializes the board.
    }

    public Board(boolean initialize) {
        this.grid = new char[this.rows][this.cols];
        if (initialize) {
            initializeBoard();
        }
    }

    private void initializeBoard() {
        Random rand = new Random();
        for (int i = 0; i < this.rows; i++) {     // Fill the board with empty cells.
            for (int j = 0; j < this.cols; j++) {
                grid[i][j] = '.';
            }
        }
        int xRow, xCol;   // Coordinates of the initial X.
        xRow = rand.nextInt(this.rows);
        xCol = rand.nextInt(this.cols);
        this.grid[xRow][xCol] = 'X';

        int oRow, oCol;   // Coordinates of the initial O.
        do {
            oRow = rand.nextInt(this.rows);
            oCol = rand.nextInt(this.cols);
        } while ((Math.abs(oRow - xRow) <= 1 && Math.abs(oCol - xCol) <= 1) || (oRow == xRow && oCol == xCol));  // The initial symbols must not be adjacent.

        this.grid[oRow][oCol] = 'O';
    }

    public boolean isEmpty(int row, int col) {
        return this.grid[row][col] == '.';
    }

    public void printBoard() {
        System.out.println("--|0|1|2|");
        for (int i = 0; i < rows; i++) {
            System.out.print(i + "| ");
            for (int j = 0; j < cols; j++) {
                System.out.print(this.grid[i][j]+ " ");
            }
            System.out.println();
        }
    }

    public boolean isFull() {
        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < this.cols; j++) {
                if (this.grid[i][j] == '.') {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean hasWinningPattern(String pattern) {  // Check horizontal, vertical and diagonal patterns.
        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j <= this.cols - 3; j++) {
                String s = "" + this.grid[i][j] + this.grid[i][j + 1] + this.grid[i][j + 2];
                if (s.equals(pattern)) {
                    return true;
                }
            }
        }

        for (int i = 0; i <= this.rows - 3; i++) {
            for (int j = 0; j < this.cols; j++) {
                String s = "" + this.grid[i][j] + this.grid[i + 1][j] + this.grid[i + 2][j];
                if (s.equals(pattern)) {
                    return true;
                }
            }
        }
        for (int i = 0; i <= this.rows - 3; i++) {
            for (int j = 0; j <= this.cols - 3; j++) {
                String s1 = "" + this.grid[i][j] + this.grid[i + 1][j + 1] + this.grid[i + 2][j + 2];
                String s2 = "" + this.grid[i + 2][j] + this.grid[i + 1][j + 1] + this.grid[i][j + 2];
                if (s1.equals(pattern) || s2.equals(pattern)) {
                    return true;
                }
            }
        }
        return false;
    }

    public Board copy() {
        Board newBoard = new Board(false);
        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < this.cols; j++) {
                newBoard.grid[i][j] = this.grid[i][j];
            }
        }
        return newBoard;
    }

    public ArrayList<Move> getAvailableMoves() {
        ArrayList<Move> moves = new ArrayList<>();  // List of available moves.
        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < this.cols; j++) {
                if (isEmpty(i, j)) {
                    moves.add(new Move(i, j));  // Add the move if the cell is empty.
                }
            }
        }
        return moves;
    }

    public boolean isAboutToEnd() {
        return hasWinningPattern("XOX") || hasWinningPattern("OXO") || isFull();
    }

    public boolean isValidMove(int row, int col) {
        return row >= 0 && row < this.rows && col >= 0 && col < this.cols && isEmpty(row, col);
    }

    public void makeMove(int row, int col, char player) {  // Place X or O in the selected cell.
        this.grid[row][col] = player;
    }

    public int minimax(int depth, boolean isMaxsTurn) {
        // Both winning patterns indicate a draw, as in getWinner().
        if (hasWinningPattern("XOX") && hasWinningPattern("OXO")) {
            return 0;
        }
        if (hasWinningPattern("XOX")) {  // MAX wins.
            return 10 - depth;
        }

        if (hasWinningPattern("OXO")) { // MIN wins.
            return depth - 10;
        }
        if (isFull()) {  // Full board: draw.
            return 0;
        }

        if (isMaxsTurn) { // MAX chooses the highest score.
            int bestMaxScore = Integer.MIN_VALUE;  // start with the lowest possible score.
            for (Move move : getAvailableMoves()) {
                Board newBoard = this.copy();
                newBoard.makeMove(move.getRow(), move.getCol(), 'X');
                int predictedScore = newBoard.minimax(depth + 1, false); // Evaluate the resulting MIN turn.
                bestMaxScore = Math.max(bestMaxScore, predictedScore); // Keep the highest score.
            }
            return bestMaxScore;
        } else {    // MIN chooses the lowest score.
            int bestMinScore = Integer.MAX_VALUE; // start with the highest possible score.
            for (Move move : getAvailableMoves()) {
                Board newBoard = this.copy();
                newBoard.makeMove(move.getRow(), move.getCol(), 'O');
                int predictedScore = newBoard.minimax(depth + 1, true);    // Evaluate the resulting MAX turn.
                bestMinScore = Math.min(bestMinScore, predictedScore);  // Keep the lowest score.
            }
            return bestMinScore;
        }
    }

    public Move findBestMove() {
        int bestScore = Integer.MIN_VALUE; // Initialize the best score to the lowest possible value.
        Move bestMove = null;  // No move selected yet.

        for (Move move : getAvailableMoves()) {  // First, look for an immediate MAX win without an OXO pattern.
            Board simulateMAXsWin = this.copy();
            simulateMAXsWin.makeMove(move.getRow(), move.getCol(), 'X'); // Simulate a MAX move.
            if ((simulateMAXsWin.hasWinningPattern("XOX")) && (!simulateMAXsWin.hasWinningPattern("OXO"))) {
                return move;
            }
        }

        for (Move move : getAvailableMoves()) { // Second, try to block an immediate MIN winning pattern.
            Board simulateMINsWin = this.copy();
            simulateMINsWin.makeMove(move.getRow(), move.getCol(), 'O'); // Simulate a MIN move.
            if (simulateMINsWin.hasWinningPattern("OXO")) {
                return move;
            }
        }

        for (Move move : getAvailableMoves()) {  // Third, evaluate candidate MAX moves with the original tactical checks and minimax.
            Board testBoard = this.copy();
            testBoard.makeMove(move.getRow(), move.getCol(), 'X'); // Simulate a MAX move.

            if (testBoard.hasWinningPattern("XOX")) {
                if (!hasPotentialOXO(testBoard) && !testBoard.hasWinningPattern("OXO")) {
                    return move;         // Accept a win only if the original OXO safety checks pass.
                } else {
                    continue;
                }
            }

            if (testBoard.hasWinningPattern("OXO") || hasPotentialOXO(testBoard)) {   // Reject moves that create an actual or potential OXO pattern.
                continue;
            }

            boolean leadsToImmediateLoss = false;
            for (Move MINsMove : testBoard.getAvailableMoves()) {
                Board MINsBoard = testBoard.copy();
                MINsBoard.makeMove(MINsMove.getRow(), MINsMove.getCol(), 'O'); // Simulate a MIN move.
                if (MINsBoard.hasWinningPattern("OXO")) {
                    leadsToImmediateLoss = true;  // Reject a move if MIN can form OXO immediately.
                    break;
                }
            }

            if (leadsToImmediateLoss) {
                continue;
            }

            int score = testBoard.minimax(0, false);  // Evaluate the remaining move using minimax.

            if (score > bestScore) {
                bestScore = score;
                bestMove = move;
            }
        }

        if (bestMove == null && !getAvailableMoves().isEmpty()) {  // Fall back to the first available move.
            bestMove = getAvailableMoves().get(0);
        }
        return bestMove;
    }

    private boolean hasPotentialOXO(Board board) {  // Check all directions for an OXO pattern with one missing O.
        char[][] g = board.grid;
        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < this.cols; j++) {

                if ((j <= this.cols - 3) && (g[i][j] == 'O') && (g[i][j + 1] == 'X') && (g[i][j + 2] == '.')) {
                    return true;
                } else if ((j <= this.cols - 3) && (g[i][j] == '.') && (g[i][j + 1] == 'X') && (g[i][j + 2] == 'O')) {
                    return true;
                }
                if ((i <= this.rows - 3) && (g[i][j] == 'O') && (g[i + 1][j] == 'X') && (g[i + 2][j] == '.')) {
                    return true;
                } else if ((i <= this.rows - 3) && (g[i][j] == '.') && (g[i + 1][j] == 'X') && (g[i + 2][j] == 'O')) {
                    return true;
                }
                if ((i <= this.rows - 3) && (j <= this.cols - 3) && (g[i][j] == 'O') && (g[i + 1][j + 1] == 'X') && (g[i + 2][j + 2] == '.')) {
                    return true;
                } else if ((i <= this.rows - 3) && (j <= this.cols - 3) && (g[i][j] == '.') && (g[i + 1][j + 1] == 'X') && (g[i + 2][j + 2] == 'O')) {
                    return true;
                }
                if ((i <= this.rows - 3) && (j >= 2) && (g[i][j] == 'O') && (g[i + 1][j - 1] == 'X') && (g[i + 2][j - 2] == '.')) {
                    return true;
                } else if ((i <= this.rows - 3) && (j >= 2) && (g[i][j] == '.') && (g[i + 1][j - 1] == 'X') && (g[i + 2][j - 2] == 'O')) {
                    return true;
                }
            }
        }
        return false;
    }

    public char getWinner() {
        if (hasWinningPattern("XOX") && hasWinningPattern("OXO")) {
            return '*';
        }
        if (hasWinningPattern("XOX")) {
            return 'X';
        }
        if (hasWinningPattern("OXO")) {
            return 'O';
        }
        return '.';
    }
}
