import src.Models.Student;

public class Main {
    public static void main(String[] args) {
        src.Models.Student student1 = new src.Models.Student("Alice", "Computer Science", 3, 85.0);
        src.Models.Student student2 = new src.Models.Student("Bob", "Mathematics", 2, 60.5);

        student1.displayInfo();
        System.out.println();
        student2.displayInfo();

        System.out.println("\nTotal number of students: " + src.Models.Student.getStudentCount());
    }
}