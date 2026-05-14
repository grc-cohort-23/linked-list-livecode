public class Node {
    public Node next;
    public char value;

    public Node(char _value, Node _next) {
        value = _value;
        next = _next;
    }

    // Count how many nodes are in the LinkedList
    public int size() {
        int count = 0;
        Node current = this;

        while (current != null) {
            count++;
            current = current.next;
        }

        return count;
    }

    // Removes the nth node from this one.
    public Node remove(int n) {
        if (n < 0) throw new IndexOutOfBoundsException("Index cannot be negative");
        Node current = this;
        if (n == 0) return this.next;
        for (int i=0; i < n-1; i++) {
            if (current.next == null) throw new IndexOutOfBoundsException("Index cannot exceed than list size");
            current = current.next;
        }

        current.next = current.next.next;

        return this;
    }

    // Returns a string with all nodes in this List
    public String getChain() {
        Node current = this;

        // Create a string with the
        String printString = "";

        while (current != null) {
            printString += " -> " + current.value;
            current = current.next;
        }

        printString = printString.substring(4);

        return printString;
    }
}