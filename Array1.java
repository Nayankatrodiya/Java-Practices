import java.util.*;
public class Array1 {
        public static void main(String[] args) {
        int arr[] = {200,7,4,8,92,61,1};

        int  min = arr[0];
        int max = arr[0];

        for(int i=0;i<arr.length;i++){
           if(min < arr[i]){
                min = arr[i];
           }
           if(max > arr[i]){
            max = arr[i];
           }
        }
        System.out.println("Your min ele is :"+min);
        System.out.println("Your max ele is :"+max);
    }

}

