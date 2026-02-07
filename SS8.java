import java.util.*;
public class SS8 {

    public static int BatterApproach(int arr[]){
        int n = arr.length;

        if(n == 0){
            return 0;
        }
        if(n == 1){
            return 1;
        }

        int secondLast = 0;
        int last = arr[0];

        int ans = 0;
        for(int i = 1 ; i< n ;i++){
            ans = Math.max(arr[i] + secondLast , last);
            secondLast = last ;
            last = ans;
        }
        return ans;
    }
    public static int findMaxLoot(int arr[]){
        int n = arr.length;
        int dp[] = new int[n + 1];

        // Base case

        dp[0] = 0;                 // koi bhi house nahi hai to loot 0
        dp[1] = arr[0];           
        
        // So, initially:
        //dp = [0, 6, 0, 0, 0, 0]

        for(int i = 2 ;i <=n ;i++){
            dp[i] = Math.max(arr[i-1] + dp[i-2] , dp[n-1]);
        }

        return dp[n];
    }
    public static void main(String[] args) {
        int arr[] = {6,5,5,7,4};

        System.out.println(findMaxLoot(arr));
        System.out.println(BatterApproach(arr));
    }
}
