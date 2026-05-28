package Inheritance;

class car {
    public void start() {
        System.out.println("Car has started");
    }
    public void accelerate() {
        System.out.println("Car is been accelerated");
    }
    public void changeGear() {
        System.out.println("Car has changed");
    }
}
class luxuryCar extends car {
    public void changeGear() {
        System.out.println("Car has automatically changed its gear");
    }
    public void sunRoof() {
        System.out.println("Car sun roof has opened taking 3.8s to open");
    }
}

public class carOverride {

    public static void main(String args[]) {
        car c = new car();
        c.accelerate();
        c.changeGear();
        c.start();
        luxuryCar lc = new luxuryCar(); 
        lc.accelerate();
        lc.changeGear();
        lc.start();
        lc.sunRoof();

    }
    
}
