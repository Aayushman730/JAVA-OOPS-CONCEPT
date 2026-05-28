package Inheritance;

class rectangle {
    private float length;
    private float breadth;

    public float getLength() {
        return length;
    }
    public float getBreadth() {
        return breadth;
    }

    public rectangle() {
        length = 1;
        breadth = 1;
    }

    public rectangle(float length, float breadth) {
        this.length = length;
        this.breadth = breadth;
    }

}

class cuboid extends rectangle {
    private float height;
    
    public float getHeight() {
        return height;
    }
    public cuboid() {
        height = 1;
    }
    public cuboid(float length, float breadth, float height) {
        super(length, breadth);
        this.height = height;
    }

    public double volume() {
        return getLength()*getBreadth()*height;
    }
}


public class rectangleConstructor {
    public static void main(String args[]) {
        //CONSTRUCOTR IS INITIALISED ONLY AT THE TIME OF CREATION
        cuboid cub1 = new cuboid();
        System.out.println("Volume of cuboid when no value is initialised: "+cub1.volume());

        cub1 = new cuboid(20.36f, 22.45f, 33.66f);                  //HERE ONLY THE REFERENCE IS POINTED TO THE NEW OBJECT 
        System.out.println("Volume of cuboid when value is being is initialised: "+cub1.volume());

    }
    
}
