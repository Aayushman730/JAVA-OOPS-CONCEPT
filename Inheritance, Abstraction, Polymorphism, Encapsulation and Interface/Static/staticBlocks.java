package Static;

class My {
    static int s;
    //static blocks are executed as per the order they are created 
    static {
        s = 100;
        System.out.println("Block 1");
    }
    static {
        System.out.println("Block 2");
    }
}

public class staticBlocks {
    public static void main(String args[]) {
        System.out.println("Main Method");
    }

    // static{
    //     System.out.println("Static Block 2");
    // }
    
}
