import java.util.HashMap;

public class LRUCache {

    private final int capacity;
    public final HashMap<String, Node> hm = new HashMap<>();
    private Node first;
    private Node last;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.first = null;
        this.last = null;
    }

    // chat gpt
    public void deleteLastFromCache2() {
        if (last == null) {
            return;
        }

        hm.remove(last.id);

        if (last.prev == null) {
            // only one node in cache
            first = null;
            last = null;
        } else {
            last = last.prev;
            last.next = null;
        }
    }

    // chat gpt
    public Node getFromCache2(String id) {

        if (hm.containsKey(id)) {
            Node node = hm.get(id);

            // already MRU
            if (node == first) {
                return node;
            }

            // detach node
            if (node == last) {
                last = node.prev;
                last.next = null;
            } else {
                node.prev.next = node.next;
                node.next.prev = node.prev;
            }

            // move to front
            node.prev = null;
            node.next = first;
            first.prev = node;
            first = node;

            return node;
        }

        // cache miss
        Node newNode = load(id);

        if (hm.size() == capacity) {
            deleteLastFromCache2();
        }

        // insert at front
        if (first == null) {
            first = newNode;
            last = newNode;
        } else {
            newNode.next = first;
            first.prev = newNode;
            first = newNode;
        }

        hm.put(id, newNode);
        return newNode;
    }

    public Node getFromCache(String id) {
        if (hm.containsKey(id)) {
            Node node = hm.get(id);
            // in between element
            if (node.prev != null && node.next != null) {
                node.prev.next = node.next;
                node.next.prev = node.prev;
                node.prev = null;
                node.next = first;
                first.prev = node;
                first = node;
            } else if (node.prev == null) { // first element
                // do nothing
            } else { // last element
                last = node.prev;
                node.prev.next = null;
                node.prev = null;
                node.next = first;
                first.prev = node;
                first = node;
            }
            return hm.get(id);
        } else {
            Node newNode = load(id);
            if (hm.size() == capacity)
                deleteLastFromCache();
            if (first != null) {
                newNode.next = first;
                first.prev = newNode;
                first = newNode;
            } else {
                first = newNode;
            }
            if (last == null) {
                last = newNode;
            }
            hm.put(id, newNode);
            return newNode;
        }
    }

    public Node load(String id) {
        return new Node(id);
    }

    public void deleteLastFromCache() {
        Node removeNode = last;
        hm.remove(removeNode.id);
        Node prevNode = removeNode.prev;
        prevNode.next = null;
        last = prevNode;
    }

    public void printData() {
        Node x = first;
        while (x != null) {
            System.out.print(x.id + " ");
            x = x.next;
        }
        System.out.println();
        Node y = last;
        while (y != null) {
            System.out.print(y.id + " ");
            y = y.prev;
        }
        System.out.println();
    }
}
