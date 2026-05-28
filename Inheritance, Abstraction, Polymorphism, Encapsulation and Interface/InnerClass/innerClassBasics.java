package InnerClass;

class outer{
    int x = 10;
    class inner {
        int y = 20;
        void innerDisplay() {
        System.out.println("X: "+x);
        System.out.println("Y: "+y);  
       }    
    }
    public void outerDisplay() {
        inner i = new inner();
        i.innerDisplay();
        System.out.println(i.y);
        System.out.println(x);
    }
}

public class innerClassBasics {

    public static void main(String args[]) {
        outer o = new outer();
        o.outerDisplay();
    }
    
}
