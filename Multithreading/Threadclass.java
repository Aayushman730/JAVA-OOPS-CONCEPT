class Mytest extends Thread {
    public void run() {
        int i = 1;
        while(i<2) {
            System.out.println(i+" Hello");
            i++;
        }
    }
}
class Threadclass {
    public static void main(String args[]) {
        Mytest t = new Mytest();
        t.start();                  //built-in method in thread class

        int j = 1;
        while(j<2) {
            System.out.println(j+" World");
            j++;
        }
    }
}