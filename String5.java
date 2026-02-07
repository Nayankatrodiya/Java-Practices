import java.util.*;
public class String5 {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your String:");
        String str = sc.nextLine();
        String newString =""+str.charAt(0);

        for(int i = 1;i<str.length();i++){
            
            char ch = str.charAt(i);
            char dh = str.charAt(i-1);

            if(ch != dh){
                newString+=ch;
            }else{
                continue;
            }
        }
        System.out.println(newString);
    }
}
