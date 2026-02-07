import  java.util.*;
public class Array2 {
   
    public static void main (String [] args){
        Scanner sc = new Scanner(System.in);
        System.err.println("Enter the size of an Array:");
        int size = sc.nextInt();

        int arr[] = new int [size];

        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
            System.out.print(arr[i]+" ");
        }

        System.out.println();
                
        for(int i=arr.length-1;i>=0;i--){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
}
