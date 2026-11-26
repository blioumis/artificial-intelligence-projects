import java.util.Random;
public class Maze {
    private int size;
    private double obstacleProbability;
    public Cell[][] grid;
    private Random rand = new Random();

    public Maze(int size) {
        this.size = size;
        this.grid = new Cell[size][size];
    }

    public Maze(int size, double obstacleProbability, int startX, int startY, int goalX, int goalY) {
        this.size = size;
        this.obstacleProbability = obstacleProbability;
        this.grid = new Cell[size][size];
        generateMaze(startX, startY, goalX, goalY);
    }

    private void generateMaze(int startX, int startY, int goalX, int goalY) {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                boolean obstacle = rand.nextDouble() < obstacleProbability;
                if ((i == startX && j == startY) || (i == goalX && j == goalY) || (i == size - 1 && j == 0) || (i == 0 && j == size - 1)) {
                    obstacle = false;
                }
                grid[i][j] = new Cell(i, j, obstacle);
            }
        }
        grid[size - 1][0].obstacle = false;
        grid[0][size - 1].obstacle = false;
    }

    public void setStart(int x, int y) { // Mark the starting cell.
        grid[x][y].start = true;
        grid[x][y].obstacle = false;
    }

    public void setGoal(int x, int y) {  // Mark the goal cell.
        grid[x][y].goal = true;
        grid[x][y].obstacle = false;
    }

    public int getSize() {
        return this.size;
    }

    public boolean isValidCell(int x, int y) {
        if (x >= 0 && x < size && y >= 0 && y < size && !grid[x][y].obstacle) {
            return true;
        }
        return false;
    }

    public void printMaze() {
        for (int i = 0; i < this.size; i++) {
            for (int j = 0; j < this.size; j++) {
                System.out.print(grid[i][j].showCharCells()+ " ");
            }
            System.out.println();
        }
    }
}
