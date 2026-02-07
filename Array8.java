import java.util.*;
public class Array8 {
  


    public static int kthLargest(int[] arr, int k) {
       PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        for (int num : arr) {
            maxHeap.add(num);

            if (maxHeap.size() > k) {
                maxHeap.poll();   
            }
        }

        return maxHeap.peek(); 
    }

    public static void main(String[] args) {
        int arr[] = {7, 10, 4, 3, 20, 15};
        int k = 2;

        System.out.println("Kth Largest = " + kthLargest(arr, k));
    }
}

    

