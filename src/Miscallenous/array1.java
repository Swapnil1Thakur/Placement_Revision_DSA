package Miscallenous;


//write a program to find the second_largest element in an array

public class array1 {
    static int  secondLargest(int nums[]){
        int largest = Integer.MIN_VALUE;
        int second_largest = Integer.MIN_VALUE;

        for(int i = 0; i<nums.length; i++){
            if(nums[i] > largest){
                largest = nums[i];
            }
        }

        for(int j = 0; j<nums.length ; j++){
            if(nums[j] > second_largest && nums[j] != largest){
                second_largest = nums[j];
            }
        }


        return second_largest;
    }

     public static void main(String[] args) {
         int nums[] = {1,2,3,4,5};
         System.out.println(secondLargest(nums));

     }

}
