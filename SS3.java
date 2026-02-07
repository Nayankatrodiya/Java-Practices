import java.util.*;

import javax.sound.midi.SysexMessage;
public class SS3 {
    public static ArrayList<Integer> commanEle(int arr1[],int arr2[],int arr3[]){
        HashMap <Integer , Integer> map = new HashMap<>();

        ArrayList <Integer> list = new ArrayList<>();

        for (int ele : arr1) {
            map.put(ele, 1);
        }
        for (int ele : arr2) {
            if (map.containsKey(ele) && map.get(ele) == 1)
                map.put(ele, 2);
        }

        for (int ele : arr3) {
            if (map.containsKey(ele) && map.get(ele) == 2)
                map.put(ele, 3);
        }

        for(int ele : map.keySet()){
            if(map.get(ele) == 3){
                list.add(ele);
            }
        }
        // for(int ele : arr1){
        //     if(map.containsKey(ele)){
        //         map.put(ele, map.get(ele) + 1);
        //     }
        //     map.put(ele, 1);
        // }

        // for(int num : arr2){
        //     if(map.containsKey(num)){
        //         map.put(num, map.get(num) + 1);
        //     }
        //     map.put(num, 1);
        // }

        // for(int key : arr3){
        //     if(map.containsKey(key)){
        //         map.put(key, map.get(key) + 1);
        //     }
        //     map.put(key, 1);
        // }

        // for(int ele : map.keySet()){
        //     if(map.get(ele) == 3){
        //         list.add(ele);
        //     }
        // }
        return list;
    }
    public static void main(String[] args) {
        int arr1[] = {1,2,3,4,5};
        int arr2[] = {7,5,67,98,23};
        int arr3[] = {90,67,8,2,4,5};

        ArrayList<Integer> list = commanEle(arr1, arr2, arr3);

        for(int i = 0 ; i < list.size();i++){
            System.out.print(list.get(i)+" ");
        }
        System.out.println();
    }
}
