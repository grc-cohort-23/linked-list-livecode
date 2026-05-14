public class Node {
    public char value;
    public Node next = null;

    public Node(char c, Node next){
        this.value = c;
        this.next = next;
        

    }

    public int length(){
            int count = 0;
            
            Node current = this;

            while(current != null){
                count++;
                current = current.next;
            }
            return count;
    }

}


    // public int data;       // data stored in this node
    // public ListNode next;  // a link to the next node in the list

    // public ListNode() { ... }
    // public ListNode(int data) { ... }
    // public ListNode(int data, ListNode next) { ... }