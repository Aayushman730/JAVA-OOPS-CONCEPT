class studentInfo{
    long rollNo;
    String name;
    String course;
    float m1,m2,m3;

    public double total(){
        return m1+m2+m3;
    }

    public double average(){
        return total()/3;
    }

    public String grade(){
        double cal = (total()/300)*100;
        if(cal > 70)
            return "A";
        else if(cal >=60 && cal<=69)
            return "B";
        else if(cal >=50 && cal<=59)
            return "C";
        else if(cal>=40 && cal<=49)
            return "D";
        else if(cal<40)
            return "F";
        else 
            return "Invalid Input";
    }

    public void display(){
        System.out.println("Name: "+name+"\n"+"Rollno."+rollNo+"\n"+ "course : "+course+"\n"+"Grade: "+grade());
    }

}
public class student {
    public static void main(String args[]){
        studentInfo std = new studentInfo();
        std.name = "Harsh Giri Goswami";
        std.rollNo = 24154043;
        std.course = "B.tech";
        std.m1 = 54.75f;
        std.m2 = 85.78f;
        std.m3 = 74.79f;

        System.out.println("Total:"+std.total());
        System.out.println("Average:"+std.average());
        System.out.println("Grade:"+std.grade());
        std.display();
                 
    }
    
}
