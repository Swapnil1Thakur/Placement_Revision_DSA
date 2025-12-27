package LLold;

public class basicsLL3 {
    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
        }
    }

static class LinkedList{
        Node head=null;
        Node tail=null;

        void insertAtBeginning(int val){
            Node temp = new Node(val);
            if(head==null) head=tail=temp;      //empty list
            else{                              //non empty
                temp.next=head;
                head=temp;
            }
        }

        void display(){
            Node temp=head;
            while(temp!=null){
                System.out.println(temp.data+" ");
                temp=temp.next;
            }
            System.out.println();
        }

}



    public static void main(String[] args) {

    }
}
