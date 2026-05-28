package Interface;

interface mercedesOwner {
    void maybach_SClass();
    void benz_EClass();
    void AMG1();
    void AMG_GT();
    void newSeries();
}
class billionarie implements mercedesOwner {
    String name;
    String balance;
    billionarie(String name, String balance) {
        this.name = name;
        this.balance = balance;
    }
    public void maybach_SClass() {
        System.out.println( " owned Mercedes-Maybach S-Class");
    }
    public void benz_EClass() {
        System.out.println(" owned Mercedes Benz E-Class");
    }
    public void AMG1() {
        System.out.println(" owned Mercedes AMG-ONE");
    }
    public void AMG_GT() {
        System.out.println(" owned Mercedes AMG-GT");
    }
    public void display() {
        System.out.println(name+":");
        maybach_SClass();
        benz_EClass();
        AMG1();
        AMG_GT();   
    }  
    public void newSeries() {
        display();
        System.out.println("I will visit to see New Series");
    }
    
}
class mercedesBrand {
    mercedesOwner merc_own[] = new mercedesOwner[10];
    int count = 0;
    
    public void register(mercedesOwner mo) {
        merc_own[count++] = mo;
    }
    public void newSeries() {
        for(int i=0 ;i<count ;i++) {
            merc_own[i].newSeries();
        }
    }
}
public class carOwner {

    public static void main(String args[]) {
        mercedesBrand mer_br = new mercedesBrand();
        billionarie b1 = new billionarie("David", "10000Cr");
        billionarie b2 = new billionarie("Russell", "100Cr");
        billionarie b3 = new billionarie("Virat", "10Cr");

        mer_br.register(b1);
        mer_br.register(b2);
        mer_br.register(b3);

        mer_br.newSeries();
    }
    
}
