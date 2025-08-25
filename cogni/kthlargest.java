import java.util.*;
public class kthlargest {
    public static int kelement(int[] arr,int k){
        PriorityQueue<Integer> minHeap=new PriorityQueue<>(); //min heap

        for(int num:arr){
            minHeap.add(num);
            if(minHeap.size()>k){
                minHeap.poll();
            }
        }

        return minHeap.peek();
    }
    public static void main(String[] args){
        int[] arr={1,2,3,4,5};
        int k=2;

        System.out.println(kelement(arr, k));
    }
}
