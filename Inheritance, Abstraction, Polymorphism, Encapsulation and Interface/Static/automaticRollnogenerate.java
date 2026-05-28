package Static;

import java.util.*;

class student {
    public String Name;
    public String UnivrollNo;
    public long studentNo;
    private static int count = 1;

    private static String generateRollNo() {
       Calendar cal = Calendar.getInstance();
        int year = cal.get(Calendar.YEAR);
        String rn = "Univ-"+year+"-"+count;
        count++;
        return rn;
    }

    student(String Name, long studentNo) {
        this.Name = Name;
        this.studentNo = studentNo;
        this.UnivrollNo = generateRollNo();
    }

}

public class automaticRollnogenerate {

    public static void main(String args[]) {

        student st1 = new student("Aayushman Khare", 241540);
        student st2 = new student("Rishabh Pandey", 241541);
        student st3 = new student("Aman Mani", 241542);

        System.out.println(st1.UnivrollNo);   
        System.out.println(st2.UnivrollNo);   
        System.out.println(st3.UnivrollNo);   
    }
    
}
