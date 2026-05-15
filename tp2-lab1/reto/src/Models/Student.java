package src.Models;

public class Student{
    private String name;
    private String degree;
    private int semester;
    private double averageGrade;

    private static int studentCount = 0;
    public Student(String name, String degree, int semester, double averageGrade) {
        this.name = name;
        this.degree = degree;
        this.semester = semester;
        this.averageGrade = averageGrade;
        this.studentCount++;
    }

    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Degree: " + degree);
        System.out.println("Semester: " + semester);
        System.out.println("Average Grade: " + averageGrade);
        System.out.println("Status: " + (isApproved() ? "Approved" : "Not Approved"));
    }

    public static int getStudentCount() {
        return studentCount;
    }

    public boolean isApproved() {
        return averageGrade >= 51;
    }

}