package Static;

class test{
    final int x = 10;
    final static int y;
    static{
        y = 20;
    }
    final int z;
    test(int z) {
        this.z = z;
    }
    final void display() {
        System.out.println("Hello Dunia");
    }
}
class test2 extends test {
    test2() {
        super(30);
        System.out.println("Cosntructor of sub class");
    }
    // public void display() {
    //     System.out.println("ok google");
    // }
    public void show() {
        System.out.println("show me");
    }
}
public class finalKey {

    public static void main(String args[]) {

        test t = new test(30);
        System.out.println(t.x);  
        System.out.println(test.y);  
        System.out.println(t.z);  
        


    }
    
}
