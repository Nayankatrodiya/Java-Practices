import java.util.*;
public class Array9 {
    public static String findeBiggestSubsequence(int arr[]){
        int n = arr.length;
        String nums[] = new String[n];

        for(int i = 0; i < n; i++){
            nums[i] = Integer.toString(arr[i]);
        }

        Arrays.sort(nums , (a,b) -> (b + a).compareTo(a + b));

        if(nums[0].equals("0")){
            return "0";
        }

        StringBuilder sb = new StringBuilder();
        for(String s : nums){
            sb.append(s);
        }

        return sb.toString();
    }
    public static void main(String [] args){
        int arr[] = {2,35,0,9};

        System.out.println(findeBiggestSubsequence(arr));
    }
}
