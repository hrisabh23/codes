import java.util.*;

public class missingn {
    public static int misnumber(int[] arr,int n){
        int expectedSum = n * (n + 1) / 2;
        int actualsum=0;
        for(int i=0;i<arr.length;i++){
            actualsum+=arr[i];
        }
        return expectedSum-actualsum;
    }
    public static void main(String[] args){
        int[] arr={1,2,4,5};
        int n=5;
        System.out.println(misnumber(arr, n));
    }
}
