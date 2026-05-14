public class Node {
    Node next;
    char value;

    public Node(char value, Node next){
        this.value = value;
        this.next = next;
    }

    public int length(){
        int count = 0;

        Node cur = this;

        while(cur != null) {
            count++;
            cur = cur.next;
        }

        return count;
    }
}