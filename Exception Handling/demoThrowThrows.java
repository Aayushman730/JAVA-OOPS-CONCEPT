public class demoThrowThrows {

    static double area(double length, double breadth) throws Exception{
        if(length<0 || breadth<0)
            throw new Exception();
        return length*breadth;
    }
    static void meth1() throws Exception{
        System.out.println("Area :"+area(-10,0));
    }
    public static void main(String args[]) {
        try{
        meth1();
        }
        catch(Exception e) {
            System.out.println("Length or breadth cannot be negative");
        }
    }
    
}
