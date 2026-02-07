import java.util.*;
public class SS12 {
    public static int search(int arr[] , int target, int k){
        int i = 0;
        int n = arr.length;

        while (i < n) {
            if(arr[i] == target){
                return i ;
            }

            i = i + Math.max(1 , Math.abs(arr[i] - target) / k);
        }

        return -1;
    }
    public static void main(String [] args){
        int arr[] = {20,40,50,70,70,60};
        int target = 60;


        System.out.println(search(arr, target, 20));
    }    
}
