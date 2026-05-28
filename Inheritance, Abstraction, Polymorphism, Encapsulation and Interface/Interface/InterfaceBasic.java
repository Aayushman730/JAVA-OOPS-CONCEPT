package Interface;

interface Super{
    void meth1();
    void meth2();
}

class sub implements Super {
    public void meth1() {
        System.out.println("Implemented meth1 of Interface");
    }
    public void meth2() {
        System.out.println("Implemented meth2 of Interface");
    }
    void meth3() {
        System.out.println("Meth 3 of sub class");
    }
}

public class InterfaceBasic {

    public static void main(String args[]) {

        Super sup = new sub();
        sup.meth1();
        sup.meth2();
        //.meth3();

    }
    
}
