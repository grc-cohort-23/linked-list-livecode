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
    }
}
