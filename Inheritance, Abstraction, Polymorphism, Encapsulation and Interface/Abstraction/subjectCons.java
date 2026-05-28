package Abstraction;

class subject {
    private String subId;
    private String name;
    private int maxMarks;
    private int marksObtain;

    //constructor
    public subject() {
        subId = "Please Enter some value";
        name = "No name provided";
        maxMarks = 0;
        marksObtain = 0;
    }
    public subject(String subId, String name) {
        this.subId = subId;
        this.name = name;
    }
    public subject(String subId, String name, int maxMarks) {
        this.subId = subId;
        this.name = name;
        this.marksObtain = maxMarks;
    }

    //setter method
    public void setMarksObtain(int marksObtain) {
        this.marksObtain = marksObtain;
    }
    public void setMaxMarks(int maxMarks) {
        this.maxMarks = maxMarks;
    }

    //getter method
    public int getMarksObtain() {
        return marksObtain;
    }
    public int getMaxMarks() {
        return maxMarks;
    }
    public String getName() {
        return name;
    }
    public String getSubId() {
        return subId;
    }

    //Display student details
    public String toString(){
            return "Subkject Details:\nSubjectId: "+getSubId()+"\nName: "+getName()+"\nMarks Obtained: "+getMarksObtain()+"\nMAximum Marks: "+getMaxMarks();
    }

}

public class subjectCons {
    public static void main(String args[]) {
        
        subject []sbj = new subject[3];
        sbj[0] = new subject();

        sbj[1] = new subject("BCS-404", "Python Programming");
        sbj[1].setMarksObtain(30);
        sbj[1].setMaxMarks(50);

        sbj[2] = new subject("BCS-402", "Object Oriented Programming Language", 50);
        sbj[2].setMarksObtain(22);

        for(subject s: sbj)
            System.out.println(s);

    }
    
}
