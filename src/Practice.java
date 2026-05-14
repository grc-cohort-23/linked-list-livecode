public class Practice {
    public static void main(String[] args) {
        Node myNode = new Node('w', null);
        Node otherNode = new Node('x', null);
        Node coolNode = new Node('e', null);
        Node helloNode = new Node('f', null);

        myNode.next = otherNode;
        otherNode.next = coolNode;
        coolNode.next = helloNode;

        System.out.println(myNode.size());

        System.out.println(myNode.getChain());

        System.out.println(myNode.remove(0).getChain());

        System.out.println(myNode.remove(2).getChain());
        // Node current = myNode;

        // while(current != null) {
        // System.out.println(current.value);
        // current = current.next;
        // }
    }
}
