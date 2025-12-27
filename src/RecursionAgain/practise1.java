package RecursionAgain;
//print n -> 1

public class practise1 {

    static void printNums(int n){

       //base case
        if(n==1) {
            System.out.println(1);
            return;
        }

        System.out.print(n+" ");
        printNums(n-1);
    }

    public static void main(String[] args) {
        printNums(6);
    }
}
