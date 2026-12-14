package OOPS;

public class StudentClass {

    // Creating a new data type with multiple attribute
//    public static class Student{ // This class can be defined in another file (Student.java)
//        String name;
//        int rno;
//        private double percent;
//    }

    public static void main() {
        // Creating objects, x and s are the objects
//        // ClassName ObjectName = new ClassName();
//        Student x = new Student(); // Declaring a box(dabba)
//        x.name = "Raghav"; // Initializing the box(dabba) with values
//        x.rno = 76;
////        x.percent = 92.5;
////        System.out.println(x); // OOPS.StudentClass$Student@8efb846
////        System.out.println(x.percent);
//
//
//        System.out.println(x.getPercent()); // Accessing getter function. It returns 0.0 as value is 0 during initialization
//
//        x.setPercent(45.60); // Changing the value of the private percent attribute with the help of setter function
//        System.out.println(x.getPercent());

//        Student su = new Student();
//        su.rno = 19;
//        su.name = "Sundar";
//        su.percent = 90.80;
//        System.out.println(su.name);
//        System.out.println(su.rno);
//        System.out.println(su.percent);
//        System.out.println(su.schoolName);
//
//        Student su2 = new Student("Daya", 20, 99.99);
//        System.out.println(su2.name);
//        System.out.println(su2.rno);
//        System.out.println(su2.percent);
//        System.out.println(su2.schoolName);

            System.out.println(Student.getNoOfStudents());
            Student s1 = new Student("Krishna", 20, 65);
            System.out.println(s1.getNoOfStudents());
            Student s2 = new Student("Aryan", 21, 92);
            System.out.println(s2.getNoOfStudents());
            Student s3 = new Student("Rohan", 22, 88);
            System.out.println(s3.getNoOfStudents());
    }
}
