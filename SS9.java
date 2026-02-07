import java.util.*;
public class SS9 {
    public static void mearge(int a[] , int b[] , int n , int m){
        int i = n - 1;
        int j = 0;

        while(i >= 0 && j < m){
            if(a[i] > b[j]){
                int temp = a[i];
                a[i] = b[j];
                b[j] = temp;
            }
            i--;
            j++;
        }
    }
    public static void main(String[] args) {
        int a[] = {2, 4, 7, 10};
        int b[] = {2,3};

        int n = a.length;
        int m = b.length;

        mearge(a, b, n, m);

    }
}
