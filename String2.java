import java.util.*;
public class String2 {

    public static boolean isPalindrom(String str){
        if(str.length() == 0)return true;

        int i = 0;
        int j = str.length()-1;

        while (i < j) {

            if(str.charAt(i)!= str.charAt(j)){
               return false;
            }
            i++;
            j--;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.err.println("Enter your String:");
        String str = sc.nextLine();

        System.out.println(isPalindrom(str));
    }
}
