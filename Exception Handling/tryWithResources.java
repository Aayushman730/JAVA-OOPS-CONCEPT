import java.io.FileInputStream;
import java.util.Scanner;

public class tryWithResources {
    static FileInputStream fi;
    static Scanner sc;

    static void meth() throws Exception{
        try{
        fi = new FileInputStream("\\Users\\AAYUS\\OneDrive\\Desktop\\My.txt");
        sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        }
        finally{
            fi.close();
            sc.close();
        }
    }
   
    public static void main(String args[]) throws Exception{
        meth();
        int d = sc.nextInt();
        System.out.println(d);
           
    }
}

    

