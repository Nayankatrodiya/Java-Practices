import java.util.*;
public class BinarySearch {


    public static boolean binarySearch(int arr[] , int target){
        int n = arr.length;
        int st = 0;
        int ed = n-1;

        while(st <+ ed){
            int mid = st + ed / 2;

            if(arr[mid] == target){
                return true;
            }
            else if(arr[mid] < target){
                ed = mid - 1;
            }
            else{
                st = mid + 1;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int arr[] = {32,76,34,14,97,66,12};
        int target = 12;

       System.out.println( binarySearch(arr, target) );
    }
}
