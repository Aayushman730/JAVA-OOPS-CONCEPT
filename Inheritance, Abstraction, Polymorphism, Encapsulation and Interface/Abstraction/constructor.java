package Abstraction;

class rectangle{
    private double  length;
    private double  breadth;

    public void setLength(double len){
        if(len>0)
            length = len;
        else
            length = 0;
    }

    
    public void setBreadth(double brea){
        if(brea>0)
            breadth = brea;
        else
            breadth = 0;
    }

    public rectangle() {
        length = 1;
        breadth = 1;
    }
    public rectangle(double len, double brea) {
       setLength(len);
       setBreadth(brea);
    }

    public double area(){
        return length*breadth;
    }
    
    public double perimeter(){
        return 2*(length * breadth);
    }
}

public class constructor {

    public static void main(String args[]) {
        rectangle rec1 = new rectangle();
        rectangle rec2 = new rectangle(-12.56, -45.87);

        //non-parameterized constructor

        System.out.println("Non-parameterized constructor: ");
        System.out.println("Area: "+rec1.area());
        System.out.println("Perimeter: "+rec1.perimeter());

        //parameterised constructor
        System.out.println("Parameterized constructor:");
        System.out.println("Area: "+rec2.area());
        System.out.println("Perimeter: "+rec2.perimeter());
    }    
}
