package Abstraction;

class product {
    private long itemNo;
    private String name;
    private double price;
    private int qty;

    public product(long itNo, String Name){
        itemNo = itNo;
        name = Name;
    }

    public product(long itNo, String Name, double prc, int qtty) {
        itemNo = itNo;
        name = Name;
        price = prc;
        qty = qtty;
    }

    public long getItemNo(){
        return itemNo;
    }
    public String getName(){
        return name;
    }
    public double getPrice(){
        return price;
    }
    public int getQty(){
        return qty;
    }
}
public class productConstructor {

    public static void main(String args[]) {
        product pdt1 = new product(12254585, "colgate");
        product pdt2 = new product(68468461,"DantKanti", 60.99, 1);

        System.out.println("Product Details: ItemNo:"+pdt1.getItemNo()+" Name: "+pdt1.getName()+" Price: "+pdt1.getPrice()+" Quantity: "+pdt1.getQty());
        System.out.println("Product Details: ItemNo:"+pdt2.getItemNo()+" Name: "+pdt2.getName()+" Price: "+pdt2.getPrice()+" Quantity: "+pdt2.getQty());
    }
    
}
