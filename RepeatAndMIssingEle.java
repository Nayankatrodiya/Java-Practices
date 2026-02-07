import java.util.*;
public class RepeatAndMIssingEle {

    public static int[] findRepeatMissing(int arr[]){
        int n = arr.length;
        int totalSum = n * ( n + 1) / 2;
        int totalSumSqure = n * ( n + 1) * ( 2 * n + 1) / 6;

        int arrSum = 0;
        int arrSumSqure = 0;

        for(int num : arr){
            arrSum += num;
            arrSumSqure += num * num;
        }

        int diff = arrSum - totalSum;
        int diffsqure = (arrSumSqure - totalSumSqure ) / diff;

        int a = (diff + diffsqure) / 2;
        int b = a - diff;

        return new int[]{a,b};

    }
    public static void main(String[] args){
        int arr[] = {1,3,4,5,5,6};

        int res[] =  findRepeatMissing(arr);

        System.out.println("Output:"+res[0] +","+res[1]);
    }    
}
