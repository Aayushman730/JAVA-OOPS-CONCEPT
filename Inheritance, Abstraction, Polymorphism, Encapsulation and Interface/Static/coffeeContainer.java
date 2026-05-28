package Static;

class coffeeMachine {
    private float coffeeQty;
    private float milkQty;
    private float waterQty;
    private static coffeeMachine my = null;

    private coffeeMachine() {
        coffeeQty = 0.023f;
        milkQty = 1.0f;
        waterQty = 2.0f;
    }

    public static coffeeMachine getInstance() {
        if(my == null)
            my = new coffeeMachine();
        return my;
    } 

}

public class coffeeContainer {

    public static void main(String args[]) {

        coffeeMachine m1 = coffeeMachine.getInstance();
        coffeeMachine m2 = coffeeMachine.getInstance();

        System.out.println(m1+" "+m2);
        if(m1 == m2){
            System.out.println("Same");
        }
    }

}
