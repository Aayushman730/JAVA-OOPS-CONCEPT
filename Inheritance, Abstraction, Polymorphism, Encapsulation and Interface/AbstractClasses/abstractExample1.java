package AbstractClasses;

abstract class parent {
    parent() {
        System.out.println("Parent Constructor");
    }
    public void meth1() {
        System.out.println("meth1 is declared");
    }
   // abstract public void  meth2();
}

class child extends parent{
    child() {
        System.out.println("child Constructor");
    }
    public void meth2() {
        System.out.println("Meth2 is declared");
    }
}

public class abstractExample1 {

    public static void main(String args[]) {
        child ch =new child();
        ch.meth1();
        ch.meth2();
        
    }
    
}
