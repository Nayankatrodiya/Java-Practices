import java.util.*;
public class Array4 {
    public static void main(String[] args) {
        int arr[] = {1,3,4,5};
        int n = arr.length +1;
        int totalSum = n * ( n + 1) / 2;   
        int arrSum = 0;   
        
        for(int sum : arr){
            arrSum +=  sum;
        }

        int missing = totalSum - arrSum;

        System.out.println(missing);
    }
}
