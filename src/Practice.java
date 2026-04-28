public class Practice {
    public static void main(String[] args) {
        Node myNode = new Node('w', null);
        Node otherNode = new Node('x', null);
        Node coolNode = new Node('e', null);

        myNode.next = otherNode;
        otherNode.next = coolNode;
        //coolNode.next = myNode; 

        Node curent = myNode;

        while(curent != null){
            System.out.println(curent.value);
            curent = curent.next;
        }

    
        // System.out.println(myNode.value);
        // System.out.println(myNode.next.value);
        // System.out.println(myNode.next.next.value);
    }
}
