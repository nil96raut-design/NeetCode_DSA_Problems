class LinkedList {

    // Node class
    private static class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
            this.next = null;
        }
    }

    private Node head;
    private int size;

    // Constructor
    public LinkedList() {
        head = null;
        size = 0;
    }

    // Get value at index
    public int get(int index) {

        if (index < 0 || index >= size) {
            return -1;
        }

        Node current = head;

        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        return current.val;
    }

    // Insert at head
    public void insertHead(int val) {

        Node newNode = new Node(val);

        newNode.next = head;
        head = newNode;

        size++;
    }

    // Insert at tail
    public void insertTail(int val) {

        Node newNode = new Node(val);

        if (head == null) {
            head = newNode;
        } else {

            Node current = head;

            while (current.next != null) {
                current = current.next;
            }

            current.next = newNode;
        }

        size++;
    }

    // Remove node at index
    public boolean remove(int index) {

        if (index < 0 || index >= size) {
            return false;
        }

        // Remove first node
        if (index == 0) {
            head = head.next;
            size--;
            return true;
        }

        Node current = head;

        // Find previous node
        for (int i = 0; i < index - 1; i++) {
            current = current.next;
        }

        // Skip the node to be removed
        current.next = current.next.next;

        size--;

        return true;
    }

    // Return all values
    public ArrayList<Integer> getValues() {

        ArrayList<Integer> result = new ArrayList<>();

        Node current = head;

        while (current != null) {
            result.add(current.val);
            current = current.next;
        }

        return result;
    }
}