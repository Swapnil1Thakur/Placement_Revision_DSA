package Miscallenous;
 //factorial via recursion
public class factorial {


    static int fact(int n){

        if(n==0 || n==1) return 1;
        return n * fact(n-1);

    }
     public static void main(String[] args) {
         int n = 5;
         System.out.println(fact(n));
     }
}
