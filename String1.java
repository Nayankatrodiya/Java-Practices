import java.util.*;
public class String1{
    public static boolean isBalanced(String str){
        Stack <Character> st = new Stack<>();
        int n = str.length();

        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            if(ch == '('){
                st.push(ch);
            }else{
                if(st.size() == 0) return false;
                if(st.peek() == '(') st.pop();
            }
        }
        if(st.size() > 0) return false;
        else return true;
    }
    public static void main(String[] args){
        String str = "(((())";
        System.out.println("if your String is balanced :"+ isBalanced(str));
    }
}