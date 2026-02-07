import java.util.*;
public class String10 {
    public static int minOpration(String str , String strr){
        int op = 0;
        if(str.length() != strr.length()){
            return -1;
        }
        HashMap <Character , Integer> map = new HashMap<>();

        for(int i = 0 ;i<str.length();i++){
            char ch = str.charAt(i);
            if(map.containsKey(ch)){
                map.put(ch,map.get(ch) + 1);
            }else{
                map.put(ch, 1);
            }
        }

        for(int  i= 0; i<strr.length();i++){
            char dh = strr.charAt(i);
            if(map.containsKey(dh)){
                map.put(dh, map.get(dh)-1);
            }
        }

        for(int val : map.values()){
            if(val != 0){
                return -1;
            }
        }

        int i = str.length()-1;
        int j = strr.length()-1;

        while(i >=0){
            if(str.charAt(i) == strr.charAt(j)){
                i--;
                j--;
            }else{
                op++;
                i--;
            }
            
        }
        return op;
    } 
    public static void main(String[] args) {
        String str = "EACBD";
        String strr = "EABCD";

        System.out.println(minOpration(str, strr));
    }
}
