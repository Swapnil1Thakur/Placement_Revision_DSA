package Miscallenous;

public class reverseString2 {
    static String reverseString(String s){
        StringBuilder sb = new StringBuilder(s);
        return sb.reverse().toString();
    }



    public static void main(String[] args) {
        String s = "abcd";
        System.out.println(reverseString(s));
    }
}
