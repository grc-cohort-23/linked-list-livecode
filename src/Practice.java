public class Practice {
    public static void main(String[] args) {
        Node myNode = new Node();
        myNode.value = 'x';
        Node otherNode = new Node();
        otherNode.value = 'r';
        myNode.next = otherNode;
        Node coolNode = new Node();
        coolNode.value = 'g';
        otherNode.next = coolNode;
        System.out.println(myNode.next.next.value);

        Node current = myNode;
        while (current != null) {
            System.out.println(current.value);
            current = current.next;
        }

        System.out.println(length(myNode));

        removeAt(myNode, 1);
    }

    public static int length(Node head) {
        Node curr = head;
        int count = 0;
        while (curr != null) {
            count++;
            curr = curr.next;
        }
        return count;
    }

    public static Node removeAt(Node head, int remove) {
        if (remove == 0) { return head.next; }
        Node curr = head;
        for (int i = 0; i < remove - 1; i++) { curr = curr.next; }
        curr.next = curr.next.next;
        return head;
    }
}
