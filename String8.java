import java.util.*;
public class String8 {
    public static boolean isMatch(String wild , String pattern){
        int i = 0;
        int j = 0;
        int startIndex = -1;
        int matchIndex = -1;

        while(j < pattern.length()){
            if (i < wild.length() && wild.charAt(i) == wild.charAt(j)|| wild.charAt(i) == '?'){
                i++;
                j++;
            }
            else if (i < wild.length() && wild.charAt(i) == '*'){
                startIndex = i;
                matchIndex = j;
            }
            else if (startIndex != -1){
                i = startIndex + 1;
                matchIndex++;
                j = matchIndex;
            }
            else{
                return false;
            }
        }

        while (i < wild.length() &&  wild.charAt(i) == '*'){
            i++;
        }
        return i == wild.length();
    }

    public static void main(String [] args){

        String wild = "ge*ks";
        String pattern = "geeks";

        System.out.println(isMatch(wild, pattern));
        
    }
}
