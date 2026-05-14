public class Practice {
    public static void main(String[] args) {
        Node myNode = new Node('w', null);
        Node otherNode = new Node('x', null);
        Node coolNode = new Node('e', null);
        Node helloNode = new Node('f', null);

        myNode.next = otherNode;
        otherNode.next = coolNode;
        coolNode.next = helloNode;

        int numNodes = myNode.length();
        System.out.println(numNodes);

        char toRemove = 'x';


        //coolNode.next = myNode; 
        Node curent = myNode;
        System.out.println("Before removal");
        while(curent != null){
            System.out.println(curent.value);
            curent = curent.next;
        }

        Node removed = remvoveByValue(myNode, toRemove);

        curent = myNode;
        System.out.println("After removal");
        while(curent != null){
            System.out.println(curent.value);
            curent = curent.next;
        }

    
        // System.out.println(myNode.value);
        // System.out.println(myNode.next.value);
        // System.out.println(myNode.next.next.value);
    }

    //removes first matching node with the inputed value. if value not found nothing is removed
    public static Node remvoveByValue(Node head, char x){

            if(head.value == x) return head.next;

            Node cur = head;

            while(cur !=null){
                if(cur.next.value==x){
                    Node toReturn = cur.next;
                    cur.next = cur.next.next;
                    return head;
                }
            }

            return head;
    }
    public static Node remvoveByIndex(Node head, int x){

        if(x==0) return head.next;

        Node cur = head;

        for(int i = 0; i < x - 1; i++){
            cur = cur.next;
        }

        cur.next = cur.next.next;

        return head;
    }

    public static int length(Node head){
        int count = 0;

        Node cur = head;

        while(cur != null) {
            count++;
            cur = cur.next;
        }

        return count;
    }
}
