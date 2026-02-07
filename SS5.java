import java.util.*;
public class SS5 {
    public static boolean findPair(int arr[] , int target){
        HashSet <Integer> set = new HashSet<>();

        for(int ele : arr){
            if(set.contains(ele - target)){
                return true;
            }
            set.add(ele);
        }
        return false;
    }
    public static boolean broutForsefindPair(int arr[] , int target){
        int n = arr.length;
        for(int i = 0 ; i < n ;i++){
            for(int j = i+1 ; j < n ; j++){
                if(Math.abs(arr[i] - arr[j]) == target){
                    return true;
                }
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,9,25};
        int target = 24;

        System.out.println(broutForsefindPair(arr, target));
        System.out.println(findPair(arr, target));

    }
}
