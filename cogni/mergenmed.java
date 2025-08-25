import java.util.*;
public class mergenmed {
    public static double mergeandmed(int[] arr1,int[] arr2){
        int n1=arr1.length;
        int n2=arr2.length;
        int[] merged=new int[n1+n2]; 
        int i=0,j=0,k=0;
        while(i<n1&&j<n2){
            if(arr1[i]<arr2[j]){
                merged[k++]=arr1[i++];
            }else{
                merged[k++]=arr2[j++];
            }
        }

        while(i<n1){
            merged[k++]=arr1[i++];
        }
        while(j<n2){
            merged[k++]=arr2[j++];
        }

        int n=merged.length;

        if(n%2==1){
            return merged[n/2];
        }else{
            return (merged[(n/2)-1]+merged[n/2])/2.0;
        }
    }
    public static void main(String[] args){
        int[] arr1={1,2};
        int[] arr2={3,4};

        System.out.println(mergeandmed(arr1, arr2));

    }
}
