public class Node {

    public final String id;
    public Node prev;
    public Node next;

    public Node(String id) {
        this.id = id;
        this.prev = null;
        this.next = null;
    }
}
