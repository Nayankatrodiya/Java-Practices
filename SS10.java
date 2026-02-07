import java.util.*;
public class SS10 {
    public static int[] productExceptSelf(int arr[]){
        int zero = 0;
        int idx = -1;
        int prod = 1;
        int n = arr.length;

        for(int i = 0;i < n; i++){
            if(arr[i] == 0){
                zero++;
                idx = i;
            }else{
                prod *= arr[i];
            }
        }

        int res[] = new int[n];
        Arrays.fill(res, 0);

        if(zero == 0){
            for(int i = 0 ;i < n;i++){
                res[i] = prod / arr[i];
            }
        }
        else if(zero == 1)
            res[idx] = prod;
        
        return res;
    }
    public static void main(String [] args){
        int arr[] = {10,3,5,6,2};

        int ans[] = productExceptSelf(arr);

        for(int ele : ans){
            System.out.print(ele+" ");
        }

    }
}
