class MinBalanceExcep extends Exception{
    public String toString() {
        return "Minimum Balance Should be above 200";
    }
}

public class userDefinedExcep {

    static void fun2(){
       try{
         throw new MinBalanceExcep();
       }
       catch(MinBalanceExcep e){
        System.out.println("Object is created and its methods is called : ");
        System.out.println(e.toString());
       }
    }

    static void fun1() {
        fun2();
    }
    public static void main(String args[]) {
        fun1();
    }
}


