import java.util.Scanner;
// import student.Student;
import edu.uatf.tp2.lab1.model.Student;

public class App {
    public static void main(String[] args){
        Student student1 = new Student("John", "Doe", "john.doe@example.com");
        Student student2 = new Student("Jane", "Smith", "jane.smith@example.com");
        
        student2.print();
        student1.print();

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first name for student 1: ");
        student1.setFirstName(scanner.nextLine());
        System.out.print("Enter last name for student 1: ");
        student1.setLastName(scanner.nextLine());
        System.out.print("Enter email for student 1: ");
        student1.setEmail(scanner.nextLine());
        System.out.print("Enter first name for student 2: ");
        student2.setFirstName(scanner.nextLine());
        System.out.print("Enter last name for student 2: ");
        student2.setLastName(scanner.nextLine());
        System.out.print("Enter email for student 2: ");
        student2.setEmail(scanner.nextLine());

        student1.print();
        student2.print();
    }
}