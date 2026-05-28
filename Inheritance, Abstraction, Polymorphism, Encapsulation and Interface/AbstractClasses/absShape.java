package AbstractClasses;

abstract class shape{
    abstract public void area();
    abstract public void perimeter();
}

class circle extends shape{
    private double radius;

    circle(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }
    public void area() {
        System.out.println("Area: "+Math.PI*radius*radius);
    }
    public void perimeter() {
        System.out.println("Perimeter: "+2*Math.PI*radius);
    }
}

class rectangle extends shape{
    private double length;
    private double breadth;

    rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    public double getLength() {
        return length;
    }
    public double getBreadth() {
        return breadth;
    }
    public void setLength(double length) {
        this.length = length;
    }
    public void setBreadth(double breadth) {
        this.breadth =  breadth;
    }
    public void area() {
        System.out.println("Area: "+length*breadth);
    }
    public void perimeter() {
        System.out.println("Perimeter: "+2*(length+breadth));
    }
}

public class absShape {

    public static void main(String args[]) {

        circle cir = new circle(2);
        System.out.println("Circle details ");
        cir.area();
        cir.setRadius(12.56);
        cir.area();
        cir.perimeter();

        rectangle rec = new rectangle(4,5);
        System.out.println("Rectangle details: ");
        rec.area();
        rec.perimeter();
        rec.setLength(25.33);
        rec.setBreadth(25.33);
        rec.area();
        rec.perimeter();

    }
    
}
