import java.util.*;
public class Array7 {

    public static int kthSmallestEle(int arr[] , int k){
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        for(int ele : arr){
            heap.add(ele);
        
            if(heap.size() > k){
                heap.remove();
            }
       
        }

        return heap.peek();
    }
    public static void main(String [] args){
        int arr[] = {1,3,2,4,5,7};

        System.out.println(kthSmallestEle(arr,2));
    }
}
