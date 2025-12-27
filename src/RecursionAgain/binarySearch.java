package RecursionAgain;
//binary search with Recursion

public class binarySearch {

    //helper function
    static int binSearch(int arr[], int target , int st, int end){
        if(st<=end){

            int mid = st + (end-st)/2;

            if(arr[mid]==target) {
                return mid;
            }else if(arr[mid] < target){
                return binSearch(arr,target,mid+1,end);
            }else{
                return binSearch(arr,target,st,mid-1);
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,6,7,8,9,10};
        int target = 10;

        int result = binSearch(arr,target,0,arr.length-1);

        System.out.println(result);

    }
}
