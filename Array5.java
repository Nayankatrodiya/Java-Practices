import java.util.*;
public class Array5{
    public static boolean pairExists(int arr[] , int target){
        HashSet <Integer> set = new HashSet<>();

        for(int i=0;i<arr.length;i++){

            int partner = target - arr[i];

            if(set.contains(partner)){
                return true;
            }

            set.add(arr[i]);
        }
        return false;
    }
    public static void main(String[] args) {
        int arr[] = {11,15,6,8,9,10};

        int target = 16;

        System.out.println(pairExists(arr, target));
    }
}
