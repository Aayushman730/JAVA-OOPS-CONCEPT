class cal_Rectangle{
public double length;
public double breadth;

public double area(){
    return length*breadth;
}
public double perimeter(){
    return 2*(length+breadth);
}
public boolean isSquare(){
    return length == breadth;
}
}
public class rectangle {
    public static void main(String args[]){
        cal_Rectangle r = new cal_Rectangle();
        r.length = 12.56;
        r.breadth = 14.33;

        System.out.println("Area:"+r.area());
        System.out.println("Perimeter:"+r.perimeter());
        System.out.println("Equal:"+r.isSquare());
        
    }
    
}
