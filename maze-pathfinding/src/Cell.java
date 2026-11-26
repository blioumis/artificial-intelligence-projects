public class Cell {
    public int x;
    public int y;           // Cell coordinates.
    public boolean start = false;
    public boolean goal = false;     // Goal cell.
    public boolean bestPath = false;   // Cell on the best path.
    public boolean obstacle = false;

    public Cell(int x, int y, boolean obstacle) {
        this.x = x;
        this.y = y;
        this.obstacle = obstacle;
    }

    public char showCharCells() {     // S: start, G: goal, *: path, X: obstacle, .: free cell.
        if (start) {
            return 'S';
        }
        else if (goal) {
            return 'G';
        }
        else if (bestPath) {
            return '*';
        }
        else if (obstacle) {
            return 'X';
        }
        return '.';
    }
}
