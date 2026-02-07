import java.util.*;
public class String6 {
    public static String printSequence(String str[],String name){
        String ans = "";

        for(int i=0;i< name.length() ;i++){
            // char ch = name.charAt(i);
            
            if(name.charAt(i) == ' '){
                ans += "0";
            }else{
                ans += str[name.charAt(i) - 'A'];
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        String str[]
            = { "2",    "22",  "222", "3",   "33", "333",
                "4",    "44",  "444", "5",   "55", "555",
                "6",    "66",  "666", "7",   "77", "777",
                "7777", "8",   "88",  "888", "9",  "99",
                "999",  "9999" };

        String name = "GEEKSFORGEEKS";
        System.out.println(printSequence(str, name));
    }
}
