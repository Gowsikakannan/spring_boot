import java.util.HashMap;
import java.util.Map;

/**
 * LRU Cache: the node after head is most recently used;
 * the node before tail is least recently used.
 */
public class LRUCache {
    private final int capacity;
    private final Map<Integer, Node> cache;
    private final Node head;
    private final Node tail;

    public LRUCache(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than 0");
        }

        this.capacity = capacity;
        this.cache = new HashMap<>();
        head = new Node(0, 0);
        tail = new Node(0, 0);
        head.next = tail;
        tail.prev = head;
    }

    // Returns -1 if the key is absent. A successful get updates usage order.
    public int get(int key) {
        Node node = cache.get(key);
        if (node == null) {
            return -1;
        }
        moveToFront(node);
        return node.value;
    }

    // Adds a key/value pair or updates the existing value.
    public void put(int key, int value) {
        Node node = cache.get(key);

        if (node != null) {
            node.value = value;
            moveToFront(node);
            return;
        }

        node = new Node(key, value);
        cache.put(key, node);
        addAfterHead(node);

        if (cache.size() > capacity) {
            Node removed = removeBeforeTail();
            cache.remove(removed.key);
        }
    }

    private void moveToFront(Node node) {
        removeNode(node);
        addAfterHead(node);
    }

    private void addAfterHead(Node node) {
        node.prev = head;
        node.next = head.next;
        head.next.prev = node;
        head.next = node;
    }

    private void removeNode(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private Node removeBeforeTail() {
        Node node = tail.prev;
        removeNode(node);
        return node;
    }

    // Displays items from most recently used to least recently used.
    public void display() {
        Node current = head.next;
        if (current == tail) {
            System.out.println("Cache is empty.");
            return;
        }

        System.out.print("Cache (MRU -> LRU): ");
        while (current != tail) {
            System.out.print("[" + current.key + "=" + current.value + "]");
            current = current.next;
            if (current != tail) {
                System.out.print(" <-> ");
            }
        }
        System.out.println();
    }
}
