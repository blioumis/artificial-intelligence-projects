import java.util.Scanner;
public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int N;
        do {
            System.out.print("Give the size of maze N: ");
            N = readInt(input);
            if (N <= 1) {
                System.out.println("Invalid size. The grid must be at least 2x2. Try again");
            }
        } while (N <= 1);

        double p;
        do {
            System.out.print("Give the probability of the obstacles (0-1): ");
            p = readDouble(input);
            if (!Double.isFinite(p) || p < 0 || p > 1) {
                System.out.println("Invalid probability. Try again");
            }
        } while (!Double.isFinite(p) || p < 0 || p > 1);

        int startX;
        int startY;
        int goalX;
        int goalY;
        do {
            System.out.print("Give me the coordinates of S (x y): ");
            startX = readInt(input);
            startY = readInt(input);
            if (startX < 0 || startX >= N || startY < 0 || startY >= N) {
                System.out.println("Not valid coordinates, try again");
            }
        } while (startX < 0 || startX >= N || startY < 0 || startY >= N);

        do {
            System.out.print("Give me your goal coordinates G (x y): ");
            goalX = readInt(input);
            goalY = readInt(input);
            if (goalX < 0 || goalX >= N || goalY < 0 || goalY >= N) {
                System.out.println("Not valid coordinates, try again");
            }
        } while (goalX < 0 || goalX >= N || goalY < 0 || goalY >= N);

        Maze maze1 = new Maze(N, p, startX, startY, goalX, goalY);
        Maze maze2 = copyMaze(maze1);

        maze1.setStart(startX, startY);
        maze1.setGoal(goalX, goalY);

        maze2.setStart(startX, startY);
        maze2.setGoal(goalX, goalY);

        System.out.println(" UCS ");
        System.out.println("Maze:");
        maze1.printMaze();
        UCS ucs = new UCS(maze1);
        ucs.search(startX, startY, goalX, goalY);
        System.out.println("Finished Maze (UCS):");
        maze1.printMaze();

        System.out.println();

        System.out.println(" A* ");
        System.out.println("Maze:");
        maze2.printMaze();
        Astar astar = new Astar(maze2);
        astar.search(startX, startY, goalX, goalY);
        System.out.println("Finished Maze (A*):");
        maze2.printMaze();
        input.close();
    }

    // Reject non-numeric tokens instead of terminating with InputMismatchException.
    private static int readInt(Scanner input) {
        while (input.hasNext() && !input.hasNextInt()) {
            input.next();
            System.out.println("Invalid integer. Try again:");
        }
        return input.nextInt();
    }

    private static double readDouble(Scanner input) {
        while (input.hasNext() && !input.hasNextDouble()) {
            input.next();
            System.out.println("Invalid number. Try again:");
        }
        return input.nextDouble();
    }

    public static Maze copyMaze(Maze original) {
        int size = original.getSize();
        Maze copy = new Maze(size);
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                Cell c = original.grid[i][j];
                Cell newCell = new Cell(i, j, c.obstacle);
                newCell.start = c.start;
                newCell.goal = c.goal;
                newCell.bestPath = false;
                copy.grid[i][j] = newCell;
            }
        }
        return copy;
    }
}
