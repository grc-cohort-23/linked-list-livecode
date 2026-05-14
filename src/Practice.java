public class Practice {
    public static void main(String[] args) {
        System.out.println("~linked lists practice~");
        Node head = new Node('w', null);
        Node otherNode = new Node('x', null);
        Node coolNode = new Node('e', null);
        Node helloNode = new Node('f', null);

        head.next = otherNode;
        otherNode.next = coolNode;
        coolNode.next = helloNode;

        // System.out.println(head.data);
        // System.out.println(head.next.data);
        // System.out.println(head.next.next.data);

        Node current = head;

        while(current != null){
            System.out.println(current.data);
            current = current.next;
        }

        removeAt(head, 2);
        System.out.println();
        current = head;
        while(current != null){
            System.out.println(current.data);
            current = current.next;
        }
        
        System.out.println();
        System.out.println(length(head));

        
        // Node current = head;
        // System.out.println(head);
        // for(int i = 0; i < 200; i++){
        //     current.next = new Node();
        //     current.data = (char)i;
        //     current = current.next;
        // }
        // current = head;
        // while(current != null){
        //     System.out.print(current.data + ", ");
        //     current = current.next;
        // }
    }
    
    //count how many nodes are in the linked list
    public static int length(Node head){
        int size = 0;
        Node current = head;
        while(current != null){
            size++;
            current = current.next;
        }
        return size;
    }

    //remove the node at removeIdx
    //head is at index 0
    public static Node removeAt(Node head, int removeIdx){
        Node current = head;

        for(int i = 0; i < removeIdx-1; i++){
            current = current.next;
        }
        
        Node removed = current.next;
        current.next = current.next.next;
        return removed;
    }
}
