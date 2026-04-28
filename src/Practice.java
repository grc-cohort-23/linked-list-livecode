public class Practice {
    public static void main(String[] args) {
        System.out.println("~linked lists practice~");
        Node head = new Node('w', null);
        Node otherNode = new Node('x', null);
        Node coolNode = new Node('e', null);

        head.next = otherNode;
        otherNode.next = coolNode;

        System.out.println(head.data);
        System.out.println(head.next.data);
        System.out.println(head.next.next.data);

        Node current = head;

        while(current != null){
            System.out.println(current.data);
            current = current.next;
        }

        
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
}
