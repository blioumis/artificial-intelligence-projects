public class Node {
    public int x;
    public int y;
    public int cost;
    public Node parent; // Previous node in the path.

    public Node(int x, int y, int cost, Node parent) {
        this.x = x;
        this.y = y;
        this.cost = cost;
        this.parent = parent;
    }
}
