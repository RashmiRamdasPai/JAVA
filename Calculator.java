import java.util.Scanner;

public class Calculator{
       public static void main(String args[]){
              Scanner sc = new Scanner(System.in);
              System.out.println("Enter two numbers to perform the operation of your choice.");
              int a = sc.nextInt();
              int b = sc.nextInt();
              System.out.println("Enter your choice");
              int choice = sc.nextInt();
              int result = 0;
              switch(choice){
                     case 1:result = a+b;
                     System.out.println("Result is ");
                     System.out.print(result);
                            break;
                     case 2:result = a-b;
                     System.out.println("Result is ");
                     System.out.print(result);
                            break;
                     case 3:result = a*b;
                     System.out.println("Result is ");
                     System.out.print(result);
                            break;
                     case 5:result = a%b;
                     System.out.println("Result is ");
                     System.out.print(result);
                            break;
                     case 4:if(b==0){
                            System.out.println("DIVIDE BY ZERO ERROR");}
                            
                     
                            else{
                                   result = a/b;
                                   System.out.println("Result is ");
                     System.out.print(result);
                            }
                            break;
                     default:System.out.println("Invalid Choice");
                     }
                     
                     
              }

              
       }


