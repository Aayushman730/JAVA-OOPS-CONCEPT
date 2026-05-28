package AbstractClasses;

abstract class abstractdoanddont{
    abstract public void meth1();
    abstract public void meth2();
}

class sub extends abstractdoanddont {
    public void meth1(){
        System.out.println("hello!");
    }
    public void meth2(){
        System.out.println("welcome to abstract classes whcih has been overridden.");
    }
}

public class dosadndont {
    
    public static void main(String args[]) {
        sub s = new sub();
        s.meth1();
        s.meth2();
    }

}
