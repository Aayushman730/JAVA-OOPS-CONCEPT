package Inheritance;

class Super {
    public void meth1() {
        System.out.println("Meth1 is called");
    }
    public void meth2() {
        System.out.println("Meth2 is called");
    }
}
class sub extends Super {
    public void meth2() {
        System.out.println("Meth2 of sub class is called");
    }
    public void meth3() {
        System.out.println("Meth is called");
    }
}

public class dynamicMethod {

    public static void main(String args[]) {
        Super sup = new sub();
        sup.meth2();
    }
    
}
