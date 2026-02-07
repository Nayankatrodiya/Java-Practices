import java.util.*;
public class SS4 {

    
    public static int binaryCeilSearch(int arr[] , int x){
        int low = 0;
        int high = arr.length-1;
        int ans = -1;
        
        while(low <= high){
            int mid = low + ( high - low ) / 2;

            if(arr[mid] == x){
                return mid;
            }
            else if(arr[mid] < x){
                low = mid + 1;
            }
            else{
                ans = mid;
                high = mid - 1;
            }
        }
        return ans;
    }

                // Itrative way
                
    // public static int ceilSearch(int arr[] , int x){
    //     if(x <= arr[0]){
    //         return 0;
    //     }

    //     for(int i = 0 ;i <arr.length - 1;i++){
    //         if(arr[i] == x){
    //             return i;
    //         }
    //         if(arr[i] < x && arr[i+1] >= x){
    //             return i + 1;
    //         }
    //     }
    //     return -1;
    // }
    public static void main(String[] args) {
        int arr[] = {1, 2, 8, 10, 10, 12, 19};
        int x = 9;

        // System.out.println(ceilSearch(arr, x));
        System.out.println(binaryCeilSearch(arr, x));
    }
}
