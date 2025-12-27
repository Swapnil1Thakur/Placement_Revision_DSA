package Patterns;
//half pyramid of numbers

import java.util.Scanner;

//Row number repeat ho raha hai

public class pattern2C {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no. of rows: ");

        int n = sc.nextInt();

        for(int i=1; i<=n ; i++){
            for(int j=1; j<=n ; j++){
                System.out.print(i+" ");
            }
            System.out.println();
        }
    }
}
