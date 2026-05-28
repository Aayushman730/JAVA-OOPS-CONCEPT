package Inheritance;

class parent {
    public parent() {
        System.out.println("non-Parameterised Constructor of parent class is created");
    }

    public parent(int x) {
        System.out.println("Parameterised Constuctor of parent class is created");
    }
}

class child extends parent{
    public child() {
       
        System.out.println("non-parameterised constructor of Child class is created ");
    }
    public child(int a) {
        super(a);
        System.out.println("Parameterised Constructor of Child Constructor is created");
    }
}

public class BasicConstructorInInheritance {

    public static void main(String args[]) {
        child ch = new child(10);
    }
    
}
