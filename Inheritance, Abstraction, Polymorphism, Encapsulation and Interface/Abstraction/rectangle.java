package Abstraction;

class cal_Rectangle{
private double length;
private double breadth;

public double setLength(double len){
    length = len;
    return length;
}

public double setBreadth(double bre){
    breadth = bre;
    return breadth;
}
public double area(){
    return setLength(13.66)*setBreadth(15.39);
}
// public double perimeter(){
//     return 2*(length+breadth);
// }
// public boolean isSquare(){
//     return length == breadth;
// }
}
public class rectangle {
    public static void main(String args[]){
        cal_Rectangle r = new cal_Rectangle();
        // r.length = 12.56;
        // r.breadth = 14.33;

        //accessb to the private data member 
        // r.setLength(16.33);
        // r.setBreadth(13.25);


        System.out.println("Area:"+r.area());
        // System.out.println("Perimeter:"+r.perimeter());
        // System.out.println("Equal:"+r.isSquare());
        
    }
    
}
