import java.util.*;

public class displayarray{
    public static void DisplayArray(int[] array){
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
    }
    System.out.println();
}
public class lab5a{
    public static void main(String[] args){
        int[] arr ={0,5,0,3,4,2};
        System.out.println(arr + "");
        int n = arr.length;
        for(int i = 0;i<n-1;i++){
            for(int j = 0;j<n-i-1;j++){
                if(arr[j]==0 && arr[j+1]!=0){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        displayArray(arr);
    }
}