
import java.util.HashMap;

class LRUCache {

    // Node of Doubly Linked List
    class Node {
        int key;
        int value;
        Node prev;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    // HashMap stores key and corresponding node
    HashMap<Integer, Node> map;

    // Dummy head and tail nodes
    Node head;
    Node tail;

    int capacity;

    // Constructor
    public LRUCache(int capacity) {

        this.capacity = capacity;

        map = new HashMap<>();

        head = new Node(0, 0);
        tail = new Node(0, 0);

        // Connect head and tail
        head.next = tail;
        tail.prev = head;
    }

    // Remove a node from the linked list
    private void removeNode(Node node) {

        Node previous = node.prev;
        Node nextNode = node.next;

        previous.next = nextNode;
        nextNode.prev = previous;
    }

    // Add node just after head
    // This makes it the most recently used node
    private void addNode(Node node) {

        node.next = head.next;
        node.prev = head;

        head.next.prev = node;
        head.next = node;
    }

    // Get the value of a key
    public int get(int key) {

        // If key does not exist
        if (!map.containsKey(key)) {
            return -1;
        }

        Node node = map.get(key);

        // Mark this node as recently used
        removeNode(node);
        addNode(node);

        return node.value;
    }

    // Insert or update a key-value pair
    public void put(int key, int value) {

        // If key already exists
        if (map.containsKey(key)) {

            Node node = map.get(key);

            // Update its value
            node.value = value;

            // Move it to the front
            removeNode(node);
            addNode(node);

        } else {

            // Create a new node
            Node newNode = new Node(key, value);

            // Add node to HashMap
            map.put(key, newNode);

            // Add node to the front
            addNode(newNode);

            // If capacity is exceeded
            if (map.size() > capacity) {

                // Remove least recently used node
                Node lruNode = tail.prev;

                removeNode(lruNode);

                // Remove its key from HashMap
                map.remove(lruNode.key);
            }
        }
    }
}
