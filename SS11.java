import java.util.*;
public class SS11 {

    public static int minCost(int arr[]){

        Arrays.sort(arr);
        int n = arr.length;
        int mid = arr[n/2];

        int cost = 0;

        for(int num : arr){
            cost += Math.abs(num - mid);
        }

        return cost;
    }
    public static void main(String [] args){
        int arr[] ={ 1, 100 , 101};

        System.out.println(minCost(arr));
    }
}
