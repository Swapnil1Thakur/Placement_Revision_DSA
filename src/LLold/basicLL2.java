package LLold;

public class basicLL2 {


    public static void display(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data + " ");
            temp=temp.next;
        }
    }

    //insert at end
//     void insertAtEnd(int val){
//        Node temp = new Node(val);
//        Node t = head;
//        if(head==null) head=temp;
//        else {
//            tail.next = temp;
//        }
//        tail=temp;
//
//    }
    //another method
    static void insertAtEnd2(Node head, int val){
        Node temp = new Node(val);
        Node t = head;
        while(t.next!=null){
            t=t.next;
        }
        t.next=temp;
    }


    static class  Node{
        int data;
        Node next;                 //next node ka address // ye Node , aage wala  depicts->aage wala(Node) and uska so adress

        Node(int data){
            this.data=data;
        }
    }


    public static void main(String[] args) {
        basicLL2 list = new basicLL2();

        Node a = new Node(5);       //head node
        Node b = new Node(3);
        Node c = new Node(9);
        Node d = new Node(8);
        Node e = new Node(16);

        a.next=b;   //5 -> 3 9 8 16
        b.next=c;  //5 -> 3 -> 9 8 16
        c.next=d;  //5 -> 3 -> 9 -> 8 16
        d.next=e;  //5 -> 3 -> 9 ->  8 -> 16


        insertAtEnd2(a,100);
        display(a);




    }
}
