package Inheritance;

//Run-time polmorphism(through override polymorphism)

// class Super{
//     public void display() {
//         System.out.println("Super class");
//     }
// }
// class sub extends Super{
//     @Override
//     public void display() {
//         System.out.println("Sub class");
//     }
// }

//Compile time polymorphism(Through overloading)

class overload {
    public void display() {
        System.out.println("No paramter has passed");
    }
    public void display(int x) {
        System.out.println("Parameter is "+x);
    }
}


 public class polymorphism {

//     public static void main(String args[]) {
//         Super sup = new sub();
//         sup.display(); 
//     }

    public static void main(String args[]){
        overload ov = new overload();
        ov.display();
        ov.display(37);
    }
    
 }
