

public class Patterns2 {
    public static void main(String[] args){ /*Hollow butterfly{
        int n = 5;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                if( j==1 ||j==i){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            for(int j=1;j<=2*(n-i);j++)
                 System.out.print(" ");
                 for(int j=1;j<=i;j++){
                    if( j==1 ||j==i){
                        System.out.print("*");
                    }
                    else{
                        System.out.print(" ");
                    }
                }
            System.out.println();

        }
        for(int i=n;i>=1;i--){
            for(int j=1;j<=i;j++){
                if( j==1 ||j==i){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            for(int j=1;j<=2*(n-i);j++)
                 System.out.print(" ");
                 for(int j=1;j<=i;j++){
                    if( j==1 ||j==i){
                        System.out.print("*");
                    }
                    else{
                        System.out.print(" ");
                    }
                }
            System.out.println();

        }*///Hollow rhombhus//  
         /*
        int n = 5;
        for(int i =1;i<=n;i++){
            for(int j=1;j<=(n-i);j++)
                System.out.print(" ");
            for(int j=1;j<=n;j++){
                 if(i==1||j==1||i==n||j==n){
                    System.out.print("*");
                 }
                 else{
                    System.out.print(" ");
                 }
            }
                
          System.out.println();  
        }*/
        /* 
        int n=5;
        for(int i=1;i<=2;i++){
            for(int j=1;j<=n-i;j++)
                System.out.print(" ");
            for(int j=1;j<=i;j++)
                System.out.print(1+" ");
                System.out.println();}
        for (int i = 3;i<=n;i++) {
            for(int j=1;j<=n-i;j++)
                System.out.print(" ");
            for(int j=1;j<i-1;j++){
                if(j==1){
                    System.out.print(1);
                }
                for(int j=1;j<=2;j++){
                    
                }
            }
                
                System.out.println();
            
        }*/
        int n= 4;
        for(int i=0;i<n;i++){
            for(int j=1;j<=n-i;j++)
              System.out.print(i+1);
            System.out.println();
        }
    }
}
