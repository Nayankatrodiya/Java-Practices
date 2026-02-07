import java.util.*;
public class Toggel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Input the String:");

        // StringBuilder str = new StringBuilder(sc.nextLine());
        String str = sc.nextLine();

        for(int i=0;i<str.length();i++){

            boolean flag = true;  // that mean ch is capital
            char ch = str.charAt(i);

            int asci =  (int) ch;

            if(asci >= 97) flag = false;
            if(ch == ' ') continue;

            if(flag == true){
                asci += 32;
                char dh = (char) asci;
                str = str.substring(0, i) + dh + str.substring(i+1);
            }
            else{
                asci -= 32;
                char dh = (char)asci;
               str = str.substring(0, i) + dh + str.substring(i+1);
            }
        }
        System.out.println(str);
    }
}
