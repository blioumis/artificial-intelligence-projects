import java.util.Scanner;
public class Game {
    private Board board;
    private Scanner input = new Scanner(System.in);

    public Game(Board board) {
        this.board = board;
    }

    public void play() {
        board.printBoard();

        while (true) {
            System.out.println();
            System.out.println("MAX (X) is thinking...");
            Move bestMove = board.findBestMove();                // Choose a move using the original tactical checks and minimax.
            board.makeMove(bestMove.getRow(), bestMove.getCol(), 'X');  // Apply the selected MAX move.
            board.printBoard();

            if (board.isAboutToEnd()) {
                announceResult();
                break;
            }

            System.out.println();
            System.out.println("Player MIN (O) enter your move (row and col):");
            int row = readInt();
            int col = readInt();

            while (!board.isValidMove(row, col)) {
                System.out.println("Invalid placement, try again.");
                row = readInt();
                col = readInt();
            }

            board.makeMove(row, col, 'O');
            board.printBoard();
            if (board.isAboutToEnd()) {
                announceResult();
                break;
            }
        }
    }

    private int readInt() {
        while (input.hasNext() && !input.hasNextInt()) {
            input.next();
            System.out.println("Invalid integer. Try again:");
        }
        return input.nextInt();
    }

    public void announceResult() {
        char winner = board.getWinner();
        if (winner == 'X') {
            System.out.println("MAX (X) wins!");
        } else if (winner == 'O') {
            System.out.println("MIN (O) wins!");
        } else {
            System.out.println("It's a draw!");
        }
    }
}
