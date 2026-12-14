package classses;

class student {
    String student_name;
    int sid;
    char std_name;
}

public class main {
    static void main(String[] args) {

        student obj1 = new student();
        obj1.sid = 1;
        obj1.student_name = "babban";
        System.out.println(obj1.sid);
        System.out.println(obj1.student_name);

        student obj2 = new student();
        obj2.sid = 2;
        obj2.student_name = "chulbul";
        System.out.println(obj2.sid);
        System.out.println(obj2.student_name);


    }
}
