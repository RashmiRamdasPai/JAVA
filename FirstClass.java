
import java.util.*;;

public class FirstClass{
   /*   public static void table(int number){
        for(int i=1;i<=10;i++)
           System.out.println(number+" x "+i+" = "+number*i);
        }
    
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        table(number);
    }/* 
        if(number==1){
            System.out.println("1 is neither prime nor composite!");
            return;
        }
        for(int i=2;i<=(number/2);i++){
            if(number%i==0){
                System.out.println("Not a prime number.");
                return ;
            }
            
        }
        System.out.println("Yes a prime number.");
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        primeOrnot(a);*/ 
       /*  public static void average(float a,float b,float c){
            float average = (a+b+c)/3;
            System.out.println("Average is "+average);
        }
        public static void main(String args[]){
            Scanner sc = new Scanner(System.in);
            float a = sc.nextFloat();
            float b = sc.nextFloat();
            float c = sc.nextFloat();
            average(a,b,c);



        }
       
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int input =sc.nextInt();
        int sum_p=0;
        int sum_n=0;
        int sum_o=0;
        while(input==1){
            int number = sc.nextInt();
          System.out.println(input);
          if(number>0){
             sum_p++;
          }
          else if(number<0){
            sum_n++;
          }
          else {
            sum_o++;
          }
           System.out.println("Press 0 to stop and 1 to proceed");
           input = sc.nextInt();
          
        }
     System.out.println("number of positive entered integers : "+sum_p);
     System.out.println("number of negative entered integers : "+sum_n);
     System.out.println("number of entered zero integers : "+sum_o);
     }*/
    public static int gcd(int a,int b){
        int i;
        if(a>b){
            i=a;
        }
        else{
            i=b;
        }
        for( i=i;i>1;i--){
            if(a%i==0 && b%i==0)
                return i;
        }
        return 1;
        
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int number1 = sc.nextInt();
        int number2 = sc.nextInt();
        int gcd = gcd(number1,number2);
        System.out.println(gcd);

    }
}

    