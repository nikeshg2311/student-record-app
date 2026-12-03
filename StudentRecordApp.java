import java.util.ArrayList;
import java.util.List;

public class StudentRecordApp {

    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();

        students.add(new Student(101, "Arun", 85));
        students.add(new Student(102, "Bala", 45));
        students.add(new Student(103, "Charan", 72));
        students.add(new Student(104, "Deepak", 38));
        students.add(new Student(105, "Divya", 90));
        students.add(new Student(106, "Hari", 50));
        students.add(new Student(107, "Kavin", 65));
        students.add(new Student(108, "Meena", 49));
        students.add(new Student(109, "Priya", 78));
        students.add(new Student(110, "Rahul", 55));

        System.out.println("===== STUDENT RECORD APPLICATION =====");

        System.out.println("Total Students: " + students.size());

        System.out.println("\nStudent Records:");

        for (Student student : students) {
            System.out.println(student);
        }
    }
}