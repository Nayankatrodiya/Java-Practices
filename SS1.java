import java.util.*;
public class SS1 {
    public static boolean isPossible(int a[] , int b[] , int n ,int k){

        Arrays.sort(a);
        Arrays.sort(b);

        for(int i=0;i < n/2;i++){
            int temp = b[i];
            b[i] = b[n-i-1];
            b[n-i-1] = temp;
        }

        for(int i = 0; i < n; i++){
            if(a[i] + b[i] < k){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        int a[] = {2,1,3};
        int b[] = {8,7,9};

        if(isPossible(a, b, 0, 10)){
            System.out.print("YES");
        }else{
            System.out.print("NO");
        }
        
    }
}
