package Abstraction;

import java.util.Scanner;

class student {
    private String name;
    private String section;
    private long rollNo;
    private long phnNo;
    private float m1,m2,m3;
    private String[] subjects;


    public student(String name, long rollNo, String section, String[] sub) {
        this.name = name;
        this.rollNo = rollNo;
        this.section = section;
        this.subjects = sub;
    }
    public String getName() {
        return name;
    }
    public long getrollNum() {
        return rollNo;
    }
    public String getSection() {
        return section;
    }
    public long getphoneNum() {
        return phnNo;
    }
    public float getMarks1() {
        return m1;
    }
    public float getMarks2() {
        return m2;
    }
    public float getMarks3() {
        return m3;
    }
    public String[] getSubjects() {
        return subjects;
    }
    public void setm1(float marks1) {
        this.m1 = marks1;
    }
    public void setm2(float marks2) {
        this.m2 = marks2;
    }
    public void setm3(float marks3) {
        this.m3 = marks3;
    }
    public void setm1(long phnNum) {
        this.phnNo = phnNum;
    }

    public String toString() {
        String str = "";
        for(String s: subjects) {
            str += s+" ";
        }
        return "Name: "+getName()+"\nRollNum: "+getrollNum()+"\nSection: "+getSection()+"\nPhoneNum: "
        +getphoneNum()+"\nSubjects: "+str+"\nMarks:\n"+getMarks1()+"\n"+getMarks2()+"\n"+getMarks3();
    }

}

public class arrayOfObj {
    public static void main(String args[]) {
        student []std = new student[3];

        String[] sub1 = {"Object Oriented Programming", "Python Programming", "TAFL"};
        String[] sub2 = {"Object Oriented Programming", "Python Programming", "TAFL"};
        String[] sub3 = {"Object Oriented Programming", "Python Programming", "TAFL"};

        std[0] = new student("Harsh Giri", 24154044, "CSEDS",sub1);
        std[1] = new student("Dhruv N Seth", 24154048, "CSEDS",sub2);
        std[2] = new student("Kamal Sharma", 24154045, "CSEDS",sub3);

        Scanner op = new Scanner(System.in);
        System.out.println("Entering the marks of "+std[0].getName());
        std[0].setm1(op.nextFloat()); 
        std[0].setm2(op.nextFloat()); 
        std[0].setm3(op.nextFloat()); 

        System.out.println("Entering the marks of "+std[1].getName());
        std[1].setm1(op.nextFloat()); 
        std[1].setm2(op.nextFloat()); 
        std[1].setm3(op.nextFloat()); 
        
        System.out.println("Entering the marks of "+std[2].getName());
        std[2].setm1(op.nextFloat()); 
        std[2].setm2(op.nextFloat()); 
        std[2].setm3(op.nextFloat()); 

        for(student onlyNum: std) {
            System.out.println(onlyNum);
        }

        op.close();
    }
    
}
