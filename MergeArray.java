import java.util.Scanner;
public class MergeArray {
    int [] array1;
    int [] array2;
    
    MergeArray(){};
    MergeArray(int []a,int []b) {
        array1=a;
        array2=b;    
    }
    //Method to merge both arrays
    public int[] merging(){
        int i=0;
        int alength=0;
        int blength=0;
        
        while(array1[i]!=NULL){
           alength++;
           i++;
        }
        i=0;
        
        while(array2[i]!=0){
            blength++;
            i++;
         }
         
         int []c= new int[alength+blength];
         for( int j=0;j<alength;j++){
            c[i] =array1[i];
         }
         for( int j=0;i<blength;j++){
            c[alength+j] =array2[j];
         }
         
         return c;

    }
    
    
    public int[] sortArray(int [] A,int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<n-i-j;j++){
                if(A[i]>A[i+1]){
                    int temp=A[i];
                    A[i]=A[i+1];
                    A[i+1]=temp;
                }
            }
        }return A;
    }
    public void displayArray(int[] A){
        for(int i:A){
            System.out.println(i+ "");
        }
    }
    //Method to take input from user for array
    public int[] takeInput(String statement,Scanner scanner){
        System.out.println(statement);
        int n=scanner.nextInt();
        int [] arr=new int[n];
        System.out.println("Enter"+n+ " elements in unsorted order:");
        for( int j=0;j<n;j++){
            arr[j] =scanner.nextInt();}
            return arr;
}
public static void main(String[] args) {
    MergeArray Obj1=new MergeArray();
    MergeArray Obj2 = new MergeArray();
    Scanner input = new Scanner(System.in);

    int [] a=Obj1.takeInput("enter the no of elements for the first array:", input);
    int [] b=Obj2.takeInput("enter the no of elements for the second array:", input);
    //Creating object of merge arrays
    MergeArray Obj = new MergeArray(a,b);
     int[] d=Obj.merging();
     //Sort the merged array
     int i=0;
     int totallength=0;
     while(d[i]!=0){
        totallength++;
        i++;
     }
     int[] sortedArray = Obj.sortArray(d,totallength);
     //Display
     System.out.println("Sorted Merged Array:");
     Obj.displayArray(sortedArray);
     

}
}