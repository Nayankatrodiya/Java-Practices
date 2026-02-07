import java.util.*;
public class String3 {
    public static int removelStack(String str){
        if(str.length() == 0) return 0;

        Stack <Character> st = new Stack<>();

        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            if(ch =='('){
                st.push(ch);
            }else if(ch == ')'){
                if(!st.isEmpty() && st.peek() == '('){
                    st.pop();
                }
            }else{
                st.push(ch);
            }
        }
        return st.size();
    }


    public static int removel(String str){
        if(str.length() == 0)return 0;

        int open = 0;
        int remov = 0;

        for(int i=0;i<str.length();i++){

            char ch = str.charAt(i);

            if(ch == '(') {
                open++;
            }
            else if(ch ==')'){
                if(open > 0){
                    open--;
                }else{
                    remov++;
                }
            }
        }  
        return remov + open;
    }
    public static void main(String[] args) {
        String str ="((((())";
        System.out.println("Using Itrative way" + removel(str));
        System.out.println("Using stack " + removelStack(str));
    }
}
