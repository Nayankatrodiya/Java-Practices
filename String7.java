import java.util.*;
public class String7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your String:");
        String str = sc.nextLine();

        HashMap <Character,Integer> map = new HashMap<>();
        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);

            if(map.containsKey(ch)){
                map.put(ch, map.get(ch)+1);
            }else{
                map.put(ch, 1);
            }
        }

        for(Map.Entry<Character, Integer> entry: map.entrySet()){
                if(entry.getValue() > 1){
                    System.out.println( entry.getKey() + " Frq is:"+entry.getValue());
                }
        }
    }     
}
