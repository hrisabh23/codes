import java.util.*;

public class bisearch {
    public static int binarysearch(int[] arr,int target){
        int n=arr.length;
        int left=0;
        int right=n-1;

        while(left<=right){
            int mid=left+(right-left)/2;

            if(arr[mid]==target){
                return mid;
            }else if(arr[mid]<target){
                left=mid+1;
            }else{
                right=mid-1;
            }
        }
        return -1;
    }
    
    public static void main(String[] args){
        int[] arr={1,2,3,4,5};
        int target=2;

        int index=binarysearch(arr, target);
        if(index==-1){
            System.out.println("Target not found");
        }else{
            System.out.println("Target found"+ "="+index);
        }
    }
}
