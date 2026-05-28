import java.util.Scanner;

class tryCatch {
    public static void main(String rags[]) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        try{
        int c = a/b;
        System.out.println("Division of two Number: "+c);
        }
        catch(ArithmeticException e){
            System.out.println(e+" : Division by zero is not possible , try using another denominator");
        }

        System.out.println("Concept of Exception Handling");

    }
}