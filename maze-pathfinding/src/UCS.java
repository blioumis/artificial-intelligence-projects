import java.util.ArrayList;
public class UCS {

    private Maze maze;
    private int size;
    private int expansions = 0;
    private double[][] costSoFar; // Best known path cost to each cell.
    private int[][] directions = { {-1, 0}, {1, 0}, {0, -1}, {0, 1} , {-1, -1}, {-1, 1}, {1, -1}, {1, 1}}; // Four orthogonal and four diagonal directions.

    public UCS(Maze maze) {
        this.maze = maze;
        this.size = maze.getSize();

        this.costSoFar = new double[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                costSoFar[i][j] = Double.MAX_VALUE; // Initialize unknown costs to a very large value.
            }
        }
    }

    public boolean search(int startX, int startY, int goalX, int goalY) {   // Uniform-cost search.
        ArrayList<Node> list = new ArrayList<>();
        list.add(new Node(startX, startY, 0, null));
        costSoFar[startX][startY] = 0;

        while (!list.isEmpty()) {
            Node current = getMinCostNode(list);
            list.remove(current);               // Remove the node with the lowest g(n).

            if (current.x == goalX && current.y == goalY) {
                markPath(current);
                System.out.println("Found a path with cost: "+current.cost);
                System.out.println("Number of expansions: "+expansions);
                return true;
            }

            if (current.cost > costSoFar[current.x][current.y]) {   // Skip outdated nodes when a cheaper path is already known.
                continue;
            }

            expansions++;

            for (int[] dir : directions) {  // Explore all eight directions.
                int newX = current.x + dir[0];
                int newY = current.y + dir[1];
                if (maze.isValidCell(newX, newY)) {   // Check that the destination is valid.
                    int newCost = current.cost + 1;
                    if (newCost < costSoFar[newX][newY]) {  // Keep the new path only if it is cheaper.
                        costSoFar[newX][newY] = newCost;
                        list.add(new Node(newX, newY, newCost, current));
                    }
                }
            }
            if (current.x == size - 1 && current.y == 0) {  // Teleport from the bottom-left to the top-right corner.
                int newCost = current.cost + 2;
                if (newCost < costSoFar[0][size - 1]) {
                    costSoFar[0][size - 1] = newCost;
                    list.add(new Node(0, size - 1, newCost, current));
                }
            } else if (current.x == 0 && current.y == size - 1) {   // Teleport in the opposite direction.
                int newCost = current.cost + 2;
                if (newCost < costSoFar[size - 1][0]) {
                    costSoFar[size - 1][0] = newCost;
                    list.add(new Node(size - 1, 0, newCost, current));
                }
            }
        }
        System.out.println("Path from S to G not found");
        return false;
    }

    public Node getMinCostNode(ArrayList<Node> list) {  // Find the node with the lowest g(n).
        Node minNode = list.get(0);
        for (Node node : list) {
            if (node.cost < minNode.cost) {
                minNode = node;
                if (minNode.cost == 0) {
                    break;
                }
            }
        }
        return minNode;
    }

    private void markPath(Node node) {
        Node current = node;
        while (current != null && !maze.grid[current.x][current.y].start) {
            maze.grid[current.x][current.y].bestPath = true;
            current = current.parent;
        }
    }
}
