package LLold;

public class lengthofLL {

    public static int length(Node head){
        int count=0;
        while(head!=null){
            count++;
            head=head.next;
        }
        return count;
    }

    static class  Node{
        int data;
        Node next;                 //next node ka address // ye Node , aage wala  depicts->aage wala(Node) and uska so adress

        Node(int data){
            this.data=data;
        }
    }
    
    public static void main(String[] args) {
        Node a = new Node(5);
        //System.out.println(a.next);    //kuch naa hota aage toh null hota

        Node b = new Node(3);
        Node c = new Node(9);
        Node d = new Node(8);
        Node e = new Node(16);                   //5 3 9 8 16

        a.next=b;  //5->3             //address connect ho rhe h basically
        b.next=c;  //5->3->9
        c.next=d;  //5->3->->9->8
        d.next=e;  //5->3->9->8->16
        System.out.println(length(a));

    }
}
