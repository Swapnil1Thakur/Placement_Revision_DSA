package RecursionAgain;


// sum of N numbers -> sum of (n -> 1)
public class practise2 {
    static int sum(int n){

        if(n==1){
            return 1;
        }
        return n +  sum(n-1);
    }

    public static void main(String[] args) {
        System.out.println(sum(4));
    }
}
