import java.util.*;

public class swap {
    public static void change(int a , int b){
        int temp = a;
        a = b;
        b = temp;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int a = sc.nextInt();
        int b = sc.nextInt();

        change(a, b);

    }
}
