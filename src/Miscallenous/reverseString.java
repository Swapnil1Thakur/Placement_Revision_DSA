package Miscallenous;
//reverse the string by words
public class reverseString {
    static String stringReverse(String s){


        String[] words = s.trim().split(" ");

        StringBuilder sb = new StringBuilder();

        for(int i = words.length-1 ; i>=0 ; i--){
            if(words[i].length() > 0){
                sb.append(words[i]);
                sb.append(" ");
            }
        }

        return sb.substring(0 , sb.length()-1).toString();
    }



    public static void main(String[] args) {
        String s = "abcd cdffg";
        System.out.println(stringReverse(s));
    }
}
