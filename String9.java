import java.util.*;
public class String9 {
    public static int longestPreffixSuffix(String str){
        int n = str.length();
        int length = 0;
        int i = 1;
        int arr[] = new int [n];

        while(i < n){

            if(str.charAt(i) == str.charAt(length)){
                length++;
                arr[i] = length;
                i++;
            }
            else{
                if(length != 0){
                    length = arr[length - 1];
                }
                else{
                    arr[i] = 0;
                    i++;
                }
            }
        }
        return arr[n - 1];
    }
    public static void main(String[] args) {
        String str = "abcdabc";
        System.out.println(longestPreffixSuffix(str));
    }
}
