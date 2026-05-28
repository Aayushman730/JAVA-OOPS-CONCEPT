class Mythread extends Thread {
        Mythread(String name){
            super(name);
        }
        public void run() {
            int count = 1;
            while(true) {
                System.out.println(count++);
                try{
                Thread.sleep(100);
                }
                catch(InterruptedException e) {
                    System.out.println(e);
                }
            }
        }
    } 
public class constructorThread {
    public static void main(String args[]) {
        Mythread t = new Mythread("My first thread constructor");
        // System.out.println(t.getName());
        // System.out.println(t.getState());
        // System.out.println(t.getPriority());
        // System.out.println(t.isDaemon());
        // System.out.println(t.isAlive());

        t.start();
        // t.interrupt();
    }
    
}
