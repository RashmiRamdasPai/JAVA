import java.util.*;
public class Fibonacci {
   public static void fibonacci(int n){
        
        int f1=0;
        int f2=1;
        int f=0;
        for(int i=1;i<=n;i++){
        System.out.print(f+" ");
            f1=f2;
            f2=f;
            f=f1+f2;
        }  
   } 
   public static void main(String args[]){
     Scanner sc = new Scanner(System.in);
     int number=sc.nextInt();
     fibonacci(number);

   }
}
