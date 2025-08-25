import java.util.*;
public class duplicate {
    public static void main(String[] args){
        int[] arr={1,2,2,3,4,5,5,5,6};

        Set<Integer> seen=new HashSet<>();
        Set<Integer> duplicates=new HashSet<>();

        for(int i=0;i<arr.length;i++){
            if(!seen.add(arr[i])){
                duplicates.add(arr[i]);
            }
        }

        System.out.println(duplicates);

    }
}
