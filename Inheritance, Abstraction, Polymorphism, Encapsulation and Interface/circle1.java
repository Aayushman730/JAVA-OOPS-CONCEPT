class cirProp_Behav{
    public double radius;

    public double area(){
        return Math.PI*radius*radius;
    }
    public double perimeter(){
        return Math.PI*2*radius;
    }
}
public class circle1 {
    public static void main(String args[]){
        cirProp_Behav c = new cirProp_Behav();

        c.radius = 2.4455;
        
        System.out.println("Area: "+c.area());
        System.out.println("Perimeter: "+c.perimeter());
    }
}