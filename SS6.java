import java.util.*;
public class SS6 {
    public static int majorityEle(int arr[]){
        int n = arr.length;

        HashMap<Integer , Integer> map = new HashMap<>();
        for(int ele : arr){
            if(map.containsKey(ele)){
                map.put(ele, map.get(ele) + 1);
            }else{
                 map.put(ele, 1);
            }

            if(map.get(ele) > n / 2){
                return ele;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int arr[] = {1, 1, 2, 1, 3, 5, 1};

        System.out.println(majorityEle(arr));
    }
}
