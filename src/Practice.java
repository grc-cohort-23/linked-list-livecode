public class Practice {
    public static void main(String[] args) {
        
        Node myNode     = new Node('w', null);
        Node otherNode  = new Node('x',null);
        Node coolNode   = new Node('e', null);
        Node helloNode   = new Node('f', null);
        myNode.next     = otherNode;
        otherNode.next  = coolNode;
        coolNode.next   = helloNode; 

        // Node current    = myNode;

        // while(current != null){
        //     System.out.println(current.value);
        //     current = current.next;
        // }
        // int numNodes= length(myNode);
        // System.out.print(numNodes);

        Node newHead = removeAt(myNode, 0);
        Node current2    = newHead;

        while(current2 != null){
            System.out.println(current2.value);
            current2 = current2.next;
        }
    }
    public static int length(Node head){
        int count = 0;
        
        Node current = head;

        while(current != null){
            count++;
            current = current.next;
        }
        return count;
    }
    public static Node removeAt(Node head, int idx){
        Node current = head;
        if (idx < 0) {
            return head;
        }
        if(head.value == 0){
            return head.next;
        }

        for(int i = 0; i < idx -1; i++){
            current = current.next;
        }
        current.next = current.next.next;
        return head;
    }
}
