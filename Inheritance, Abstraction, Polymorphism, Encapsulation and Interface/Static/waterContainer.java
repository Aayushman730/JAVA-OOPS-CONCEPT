package Static;

class waterMachine{
    private int waterCont;
    private float waterQty;
    private static waterMachine my;
    
    private waterMachine() {
        waterCont = 1;
        waterQty = 20.0f;
    }

    public static waterMachine getInstance() {
        int count  = 1;
        if(count <= 5){
            my = new waterMachine();
            count++;
        }
        return my;
    }
}

public class waterContainer {

    public static void main(String arhgs[]) {

        waterMachine m1 = waterMachine.getInstance();
        waterMachine m2 = waterMachine.getInstance();
        waterMachine m3 = waterMachine.getInstance();
        waterMachine m4 = waterMachine.getInstance();
        waterMachine m5 = waterMachine.getInstance();
        waterMachine m6 = waterMachine.getInstance();

        System.out.println(m1+" "+m2+" " +m3+" "+m4+" "+m5+" "+m6);

        if(m1 == m2 && m2 == m3){
            System.out.println("Same");
        } else{
            System.out.println("Not Same");
        }

    }
}
