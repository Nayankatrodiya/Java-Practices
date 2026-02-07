import java.util.*;
public class Array3 {
    public static void main(String[] args){
        int arr[] = {21,-1,4,6,-2,-1,5};
        int  currSum = 0;
        int  maxSum = Integer.MIN_VALUE;

        for(int i=0;i<arr.length;i++){
            
           currSum += arr[i];

           if(currSum > maxSum){
            maxSum = currSum;
           }
           if(maxSum < 0){
                maxSum = 0;
           }
           
        }

        System.out.println("Max sum is :"+ maxSum);
    }
}
