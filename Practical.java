import java.util.*;
public class Practical {

    public static List<Integer> findRepeateAndMissing(int arr[] , ArrayList<Integer> list){
        HashMap <Integer,Integer> map = new HashMap<>();

        int n = arr.length;
        int arrSum = 0;
        int totalSum = n * (n + 1) / 2;
        int missing = -1;

        for(int ele : arr){
       

         arrSum += arr[ele];

            if(map.containsKey(ele)){
                map.put(ele,map.get(ele) + 1);
            }
            map.put(ele,1);

            if(map.get(ele) > 1){
                list.add(ele);
            }
        }

         missing = totalSum - arrSum;
         list.add(missing);

       
     return list;
    }
    public static void main(String [] args){
        int arr[] = {3,1,2,5,3};


        
        ArrayList<Integer> list = new ArrayList<>();
        List<Integer> result = findRepeateAndMissing(arr, list);

        System.out.println(result);
        
    }
}
