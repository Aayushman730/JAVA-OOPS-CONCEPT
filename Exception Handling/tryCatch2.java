public class tryCatch2 {
    public static void main(String args[]) {
        int []arr = {3,7,5,9,20};
        try{
        int c = arr[4]/arr[2];
        System.out.println(c);
        
        System.out.println(arr[6]);
        }
        catch(ArrayIndexOutOfBoundsException n) {
            System.out.println(n+" : Index of an array can't be more as defined");
        }
        System.out.println("Exception handling using try catch");
    }    
}
