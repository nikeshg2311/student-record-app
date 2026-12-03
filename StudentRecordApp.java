import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StudentRecordApp {

    // Search student by ID
    public static Optional<Student> findStudentById(
            List<Student> students, int id) {

        return students.stream()
                .filter(student -> student.getStudentId() == id)
                .findFirst();
    }

    // Display search result
    public static void searchStudent(
            List<Student> students, int id) {

        System.out.println("\nSearching for Student ID: " + id);

        Optional<Student> result =
                findStudentById(students, id);

        result.ifPresentOrElse(
                student -> System.out.println(
                        "Student found: " + student),
                () -> System.out.println("Student not found.")
        );
    }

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

        System.out.println("===== STUDENT RECORD MANAGEMENT SYSTEM =====");

        System.out.println("Total Students: " + students.size());

        System.out.println("\nStudent Records:");

        for (Student student : students) {
            System.out.println(student);
        }

        // New feature: Search existing student
        searchStudent(students, 105);

        // New feature: Search nonexistent student
        searchStudent(students, 999);
    }
}