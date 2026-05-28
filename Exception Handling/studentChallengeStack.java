//UserDefined Exception

//here we can also use super keyword for better dynamically handling the exception which is executed by the set of chain  
class stackUnderFlow extends Exception {
    public String toString() {
        return "Pop Operation Cannot be performed";
    }
}
class stackOverflow extends Exception {

    public String toString() {
        return "Push Operation Cannot be performed";
    }
}

public class studentChallengeStack {
    static int top = -1;

    static void push(int a, int st[]) throws stackOverflow{
            if(top == 4)
                throw new stackOverflow();
        
            st[++top] = a;
            System.out.println("stack["+top+"] = "+st[top]);
        

    }
       static void pop(int st[]) throws stackUnderFlow{
            if(top == -1)
                throw new stackUnderFlow();
      
            top--;
            System.out.println("stack["+top+"] = "+st[top]);

    }
    public static void main(String args[]){
        int stack[] = new int[5];
        try{
        push(10, stack);
        push(15, stack);
        push(6, stack);
        push(13, stack);
        push(4, stack);
        push(3, stack);
        }
        catch(stackOverflow e){
            System.out.println(e);
        }
        try{
            pop(stack);
        }
        catch(stackUnderFlow f) {
            System.out.println(f);
        }
    }
    
}
