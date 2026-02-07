import java.util.*;
public class String4 {
    static HashMap<Character,Integer> makeFrq(String str){
        HashMap <Character,Integer> map = new HashMap<>();
        for(int i = 0 ;i < str.length(); i++){
            Character ch = str.charAt(i);
            if(!map.containsKey(ch)){
                map.put(ch,1);
            }else{
                int currFrq = map.get(ch);
                map.put(ch,currFrq+1);
            }
        }
        return map;
    }
    public static boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;
        HashMap <Character,Integer> map1 = makeFrq(s);
         HashMap <Character,Integer> map2 = makeFrq(t);
         return map1.equals(map2);
    }
    public static void main(String[] args) {
        String str = "aabacb";
        String s = "keen";
        String t = "knee";

        System.out.println(isAnagram(s,t));
    }
}
