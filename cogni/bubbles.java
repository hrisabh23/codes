import java.util.*;

public class bubbles {
    public static void bubblesort(int[] arr){
        int n=arr.length;
        for(int turn=0;turn<n-1;turn++){
            for(int j=0;j<n-1-turn;j++){
              if(arr[j]>arr[j+1]){
                  //swap
                int temp=arr[j];
                arr[j]=arr[j+1];
                arr[j+1]=temp;
              }
            }
        }
    }
    public static void printarr(int[] arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String[] args){
        int[] arr={1,23,45,12,11};
        bubblesort(arr);
        printarr(arr);
    }    
}
