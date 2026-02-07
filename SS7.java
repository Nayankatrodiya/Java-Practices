import java.util.*;
public class SS7 {
    public static int countTriples(int arr[] , int sum){
        int n = arr.length;
        int count = 0;

        Arrays.sort(arr);

        for(int i = 0 ;i < n-2 ;i++){
            int left = i + 1;
            int right = n - 1;

            while(left < right){
                int currSum = arr[i] + arr[left] + arr[right];

                if(currSum < sum){
                    count = count + (right - left);
                    left ++;
                }else{
                    right--;
                }
            }
        }
        return count;
    }
    public static void main(String[] args) {
        int arr[] = {-2, 0 , 1 , 3};
        int sum = 2;

        System.out.println(countTriples(arr, sum));
    }
}
