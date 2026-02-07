import java.util.*;
public class Array6 {
    public static int findeDupalicate(int arr[]){
        int slow = arr[0];
        int fast = arr[0];

        do{
            slow = arr[slow];
            fast = arr[arr[fast]];
        } while(slow != fast);

        fast = arr[0];

        while(slow != fast){
            slow = arr[slow];
            fast = arr[fast];
        }

        return fast;
    }
    public static void main(String [] args){
        int arr[] = {1,3,4,2,2};


        System.out.println(findeDupalicate(arr));
        
    }
}
