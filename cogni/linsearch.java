public class linsearch{
    public static int linearsearch(int[] arr,int target){
        int n=arr.length;
        for(int i=0;i<n;i++){
            if(arr[i]==target){
                return i;
            }
        }
        return -1;
    }
    
    public static void main(String[] args){
        int[] arr={1,2,3,4,5};
        int target=4;

        int index=linearsearch(arr, target);
        if(index==-1){
            System.out.println("target not found");
        }else{
            System.out.println("Target found"+ "=" + index);
        }
    }
    
}
