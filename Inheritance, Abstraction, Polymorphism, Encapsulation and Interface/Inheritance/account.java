package Inheritance;

class accountInfo {
    private String name;
    private long accNo;
    private String address;
    private String dob;
    private long phnNo;
    public double balance;

    public accountInfo(String name, long accNo, long phnNo, String dob, double balance){
        this.name = name;
        this.accNo = accNo;
        this.phnNo = phnNo;
        this.dob = dob;
        this.balance = balance;
    }
    public String getName() {
        return name;
    }
    public long getAccNum() {
        return accNo;
    }
    public String getAddress() {
        return address;
    }
    public String getDOB() {
        return dob;
    }
    public long getPhnNum() {
        return phnNo;
    }
    public void address(String address) {
        this.address = address;
    }
    public void phoneNum(long phnNo) {
        this.phnNo = phnNo;
    }
    
}

class SavingAcc extends accountInfo{

    public SavingAcc(String name, long accNo, long phnNo, String dob, double balance) {
        super(name, accNo, phnNo, dob, balance);
    }
    public void deposit(double amt){
       balance += amt;
    }
    public void withDraw(double amt){
        balance -= amt;  
    }

    public void display() {
        System.out.println("Name: "+getName()+"\nCurrentBalance: "+balance);
    }
}

public class account {
    public static void main(String args[]) {

        SavingAcc accinfo = new SavingAcc("Rakesh yadav", 68616160, 607994940, "26/02/2005", 2000);

        accinfo.deposit(500);
        accinfo.withDraw(1000);
        
        accinfo.display();
    }
    
}
