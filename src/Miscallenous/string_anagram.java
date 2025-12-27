package Miscallenous;

import java.util.Arrays;

public class string_anagram {
    public static boolean isAnagram(String s, String t){
        char[] sCharArray = s.toCharArray();
        char[] tCharArray = t.toCharArray();

        Arrays.sort(sCharArray);
        Arrays.sort(tCharArray);

        boolean result = Arrays.equals(sCharArray , tCharArray);

        if(result) return true;
        else return false;
    }


    public static void main(String[] args) {
        String s = "abcd";
        String t = "dcba";
        System.out.println(isAnagram(s,t));
    }
}
