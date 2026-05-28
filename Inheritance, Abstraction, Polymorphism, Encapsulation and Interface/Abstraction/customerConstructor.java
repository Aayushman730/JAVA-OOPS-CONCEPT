package Abstraction;

class customer {
    private String cstmId;
    private String name;
    private String address;
    private long phnNo;
    
    public customer(String custId, long phn) {
        cstmId = custId;
        phnNo = phn;
    }

    public customer(String custId, long phn, String Name) {
        cstmId = custId;
        phnNo = phn;
        name = Name;
    }

    public String getCustmId() {
        return cstmId;
    }
    
    public String getName() {
        return name;
    }
    
    public String getAddress() {
        return address;
    }
    
    public long getPhnNo() {
        return phnNo;
    }
}

public class customerConstructor {

    public static void main(String args[]) {
        customer cstm1 = new customer("kjh231", 464694456);
        customer cstm2 = new customer("kjhaih8483", 765955855, "Kamalesh");

        System.out.println("Customer Details:\n CustomId:"+cstm1.getCustmId()+"\nName: "+cstm1.getName()+"\nAddress: "+cstm1.getAddress()+"\nphoneNo: "+cstm1.getPhnNo());
        System.out.println("Customer Details:\n CustomId:"+cstm2.getCustmId()+"\nName: "+cstm2.getName()+"\nAddress: "+cstm2.getAddress()+"\nphoneNo: "+cstm2.getPhnNo());


    }
    
}
