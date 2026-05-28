package Interface;

interface Member {
    void callback();
}

class customer implements Member {
    String name;
    customer(String name) {
        this.name = name;
    }
    public void callback() {
        System.out.println("Ok, I will come for offer :" +name);
    }
}

class store {
    Member mem[] = new Member[10];
    int count = 0;

    void register(Member m) {
        mem[count++] = m;
    }
    void offer() {
        for(int i=0 ;i<count ;i++) {
            mem[i].callback();
        }
    }
}

public class storeMember {

    public static void main(String args[]) {

        store st = new store();
        customer c1 = new customer("Aman");
        customer c2 = new customer("Rishabh");
        st.register(c1);
        st.register(c2);

        st.offer();

    }
    
}
