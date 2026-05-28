package Abstraction;

class cyclinder {
    private float radius;
    private float height;

    public void setRadius(float rad) {
        radius = rad;
    }

    public void setHeight(float ht) {
        height = ht;
    }

    public cyclinder() {
        radius = 1;
        height = 1;
    }

    public cyclinder(float rad, float ht) {
        setRadius(rad);
        setHeight(ht);
    }

    public double curvedArea() {
        return 2*Math.PI*radius*height;
    }

    
    public double totalSurfaceArea() {
        return 2*Math.PI*radius*(radius + height);
    }
}

public class consCyclinder {
    public static void main(String args[]){
        cyclinder cyc1 = new cyclinder();
        cyclinder cyc2 = new cyclinder(15.63f, 25.34f);

        System.out.println("For non-parameterised Constructor"+"\n");
        System.out.println("Curved Area:"+cyc1.curvedArea());
        System.out.println("Total Surface Area:"+cyc1.totalSurfaceArea());

        System.out.println("For parameterised Constructor"+"\n");
        System.out.println("Curved Area:"+cyc2.curvedArea());
        System.out.println("Total Surface Area:"+cyc2.totalSurfaceArea());

    }
    
}
