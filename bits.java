public class bits {
    public static void main(String args[]){
        int n=5;
        int pos = 1;
        int bitMask = 1<<pos;
        if((bitMask & n )==0){
            System.out.println("bit is zero");
        }
        else{
            System.out.println("bits are non zero.");
        }
        int newNumber = (1<<pos)|n;
        System.out.println(newNumber);
        int clearBit2 =~(1<<2) & n;
        System.out.println(clearBit2);
    }
}
