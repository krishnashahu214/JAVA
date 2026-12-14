package OOPS;

public class Student{
    public String name;
    int rno;
    double percent;
    public final String schoolName = "TVMHS"; // This cannot be modified from anywhere but can be accessed from everywhere according to the access modifier type
    private static int noOfStudents;

    public static int getNoOfStudents(){
        return noOfStudents;
    }
    public double getPercent(){ // Getter function
        return percent;
    }

    public void setPercent(double percentage){ // Setter function
        percent = percentage;
    }

    // Default constructor
    public Student (){ // If the input is empty this constructor will run

    }
    public Student(String name, int rno, double percent){ // If the input contains value this constructor will run
        this.name = name; // name = namm;
        this.rno = rno; // rno = roll;
        this.percent = percent; // percent = per;
        noOfStudents++;
    }
}
