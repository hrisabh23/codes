import java.util.*;

public class fibonaci {
    public static int fibonaciseries(int n){
        if(n<=1){
            return n;  //Base case
        }

        return fibonaciseries(n-1)+fibonaciseries(n-2);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Type the number");
        int n=sc.nextInt();

        for(int i=0;i<n;i++){
            System.out.print(fibonaciseries(i)+" ");
        }
    }
}
