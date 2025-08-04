import java.util.*;
import java.util.Arrays;

public class sort {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int n = sc.nextInt();
        int[] arr = new int[n];


        //Create an array of size n
        System.out.println("Enter " + n + "elements of the array:");
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();

        }

        //sort the array
        Arrays.sort(arr);

        //first three in ascending order
        System.out.println("output Array:");
        int limit = Math.min(3,n);
        for(int i = 0; i < limit; i++){
            System.out.print(arr[i] + " ");
        }


        // rest othe relements
        for(int i = n-1 ; i >= limit; i--){
            System.out.print(arr[i] + " ");

        }

    }
    
}
