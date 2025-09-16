public class polymorphism {
    public void print(){
        System.out.println("In A");
    }
}
public class B extends polymorphism{
    
    public void print(){
        System.out.println("In B");
    }
}

public class C extends polymorphism{
    public void print(){
        System.out.println("In C");
    }
}
public class App{
    public static void main(String args[]){
        polymorphism a1=new polymorphism();
        B b1=new B();
        C c1=new C(); 
        a1.print();
        b1.print();
        c1.print();
        
    }
}

