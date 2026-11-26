import java.util.ArrayList;
public class Astar {

    private Maze maze;
    private int size;

    private int expansions = 0;
    private double[][] costSoFar;  // Best known path cost to each cell.
    private int[][] directions = { {-1, 0}, {1, 0}, {0, -1}, {0, 1} , {-1, -1}, {-1, 1}, {1, -1}, {1, 1}}; // Four orthogonal and four diagonal directions.
    private int goalX;
    private int goalY;

    public Astar(Maze maze) {
        this.maze = maze;
        this.size = maze.getSize();

        this.costSoFar = new double[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                costSoFar[i][j] = Double.MAX_VALUE;    // Initialize unknown costs to a very large value.
            }
        }
    }

    public boolean search(int startX, int startY, int goalX, int goalY) {   // A* search.
        this.goalX = goalX;
        this.goalY = goalY;

        ArrayList<Node> list = new ArrayList<>();
        checkNodes(list, new Node(startX, startY, 0, null));
        costSoFar[startX][startY] = 0;

        while (!list.isEmpty()) {
            Node current = list.remove(0);   // Remove the node with the lowest f(n).

            if (current.x == goalX && current.y == goalY) {
                markPath(current);
                System.out.println("Found a path with cost: "+current.cost);
                System.out.println("Number of expansions: "+expansions);
                return true;
            }

            if (current.cost > costSoFar[current.x][current.y]) {     // Skip outdated nodes when a cheaper path is already known.
                continue;
            }
            expansions++;

            for (int[] dir : directions) {      // Explore all eight directions.
                int newX = current.x + dir[0];
                int newY = current.y + dir[1];
                if (maze.isValidCell(newX, newY)) {   // Check that the destination is valid.
                    int g = current.cost + 1;
                    if (g < costSoFar[newX][newY]) {  // Keep the new path only if it is cheaper.
                        costSoFar[newX][newY] = g;
                        checkNodes(list, new Node(newX, newY, g, current));
                    }
                }
            }
            if (current.x == size - 1 && current.y == 0) {  // Teleport from the bottom-left to the top-right corner.
                int g = current.cost + 2;
                if (g < costSoFar[0][size - 1]) {
                    costSoFar[0][size - 1] = g;
                    checkNodes(list, new Node(0, size - 1, g, current));
                }

            } else if (current.x == 0 && current.y == size - 1) {  // Teleport in the opposite direction.
                int g = current.cost + 2;
                if (g < costSoFar[size - 1][0]) {
                    costSoFar[size - 1][0] = g;
                    checkNodes(list, new Node(size - 1, 0, g, current));
                }
            }
        }
        System.out.println("Path from S to G not found");
        return false;
    }

    private int heuristic(int x, int y) {   // Chebyshev heuristic, including both teleport routes.
        int hn = Math.max(Math.abs(goalX - x), Math.abs(goalY - y));
        int teleportCost1 = Math.max(Math.abs(x - (size - 1)), Math.abs(y - 0)) + 2 + Math.max(Math.abs(goalX - 0), Math.abs(goalY - (size - 1)));
        int teleportCost2 = Math.max(Math.abs(x - 0), Math.abs(y - (size - 1))) + 2 + Math.max(Math.abs(goalX - (size - 1)), Math.abs(goalY - 0));
        return Math.min(hn, Math.min(teleportCost1, teleportCost2));
    }

    private void checkNodes(ArrayList<Node> list, Node newNode) {  // Insert the node in order of f(n) = g(n) + h(n).
        int fNew = newNode.cost + heuristic(newNode.x, newNode.y);
        int index = 0;
        while (index < list.size()) {
            Node node = list.get(index);
            int fExisting = node.cost + heuristic(node.x, node.y);
            if ((fNew < fExisting) || (fNew == fExisting && newNode.cost < node.cost)) {
                break;
            }
            index++;
        }
        list.add(index, newNode);
    }

    private void markPath(Node node) {
        Node current = node;
        while (current != null && !maze.grid[current.x][current.y].start) {
            maze.grid[current.x][current.y].bestPath = true;
            current = current.parent;
        }
    }
}
