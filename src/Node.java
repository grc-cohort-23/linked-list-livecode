public class Node {
    public Node next;
    public char data;

    public Node(){
        next = null;
        data = 0;
    }

    public Node(char data){
        next = null;
        this.data = data;
    }

    public Node(char data, Node next){
        this.next = next;
        this.data = data;
    }
}