import java.util.Scanner;

public class BubbleSort{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the number of elements in the array: ");
        int n = scanner.nextInt();

        //create an array of size n
        int[] arr = new int[n];

        //enter thhe inputs array
        System.out.println("Enter " + n + " elements: ");
        for(int i =0;i < n ; i++){
            arr[i] = scanner.nextInt();

        }
        //sort the array
        buublesort(arr,n);
        //print the sorted array
        for(int i = 0; i < n ; i++){
            System.out.println(arr[i] + " ");
        }

        scanner.close();



    }

    public static void buublesort(int[] arr, int n){
        boolean swapped;

        ///outer loop
        for(int i =0 ; i < n ;i++){
            swapped = false;
            //inner loop
            for(int j = 0; j <n-i-1 ; j++){
                if(arr[j] > arr[j+1]){
                    //swapping with temp
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    swapped = true;

                }
            }
            if(!swapped){
                break;
            }
        }

        
    
    }
}





