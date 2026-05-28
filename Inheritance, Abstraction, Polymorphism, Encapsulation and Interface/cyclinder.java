class cal_Cyc{
    public double radius;
    public double height;

    public double lidArea(){
        return 2*(Math.PI * radius * radius);
    }
    public double circumference(){
        return 2*Math.PI * radius * radius;
    }
    public double totalSurfaceArea(){
        return circumference()+2*Math.PI*radius*height;
    }
    public double volume(){
        return Math.PI*radius*radius*height;
    }
}
public class cyclinder {
    public static void main(String args[]){
        cal_Cyc cyc = new cal_Cyc();

        cyc.radius = 15.32;
        cyc.height = 14.35;

        System.out.println("Area:"+cyc.lidArea());
        System.out.println("totalSurfaceArea:"+cyc.totalSurfaceArea());
        System.out.println("volume:"+cyc.volume());
    }
    
}
