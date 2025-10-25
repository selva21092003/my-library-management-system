package librarymangementsystem;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Students {
    Scanner scanner=new Scanner(System.in);
    private final List<Student> students=new ArrayList<>();
    private Integer count;

    public List<Student> getStudents() {
        return students;
    }

    public void addStudents(Student student){
        this.students.add(student);
    }

    public Integer getCount() {
        return count;
    }

    public void registerStudent(){
        Student student=new Student();
        System.out.println("Enter student name");
        student.setName(scanner.nextLine());
        System.out.println("Enter Registration number");
        student.setRegistrationNumber(scanner.nextInt());
        scanner.nextLine();
        addStudents(student);
    }

    public void showAllStudents() {
        System.out.print("                    ");
        System.out.print("SHOWING ALL STUDENTS");
        System.out.print("                    ");
        System.out.println();
        System.out.println();
        System.out.print("Student Name");
        System.out.print("              ");
        System.out.print("Registration Number");
        System.out.println();
        for (Student student : students) {
            System.out.print(student.getRegistrationNumber());
            System.out.print("              ");
            System.out.print(student.getName());
            System.out.print("              ");
            System.out.println();
        }
    }

}
