import java.util.*;
public class SS2 {
    public static void display(int arr[]){
        for(int val : arr){
            System.out.print(val+" ");
        }
        System.out.println();
    }
    public static int findMax(int arr[]){
        int mx = Integer.MIN_VALUE;

        for(int i = 0;i<arr.length;i++){
            if(arr[i] > mx){
                mx = arr[i];
            }
        }
        return mx;
    }
    public static void countSort(int arr[]){
        int n = arr.length;
        int max = findMax(arr);
        int count[] = new int[max+1];

        for(int i=0;i<arr.length;i++){
            count[arr[i]]++;
        }
        
        int k = 0;
        for(int i = 0;i<count.length;i++){
            for(int j = 0 ; j <count[i]; j++){
                arr[k++] = i;
            }
        }
    }
    public static void main(String[] args) {
        int arr[] = {0,0,1,2,2,4,2,5,1,6};
        countSort(arr);
        display(arr);
        
    }
}
