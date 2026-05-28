package Static;

class test{
    static int clgfees = 120000;
    int y = 2;

    void show() {
        System.out.println(clgfees);  
    }
    static void calClgFees() {
        int tuitionFees = 10000;
        int bookFees = 5000;
        System.out.println("Calculated College fees: "+(clgfees+tuitionFees+bookFees));
    }
}

public class demo1 {

    public static void main(String args[]) {
        test.calClgFees();
        System.out.println(test.clgfees);
        

    }
    
}
