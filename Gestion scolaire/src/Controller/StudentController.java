package Controller;

import Model.Student;
import Service.StudentService;
import java.util.List;
import java.util.Date;

public class StudentController {
    private StudentService studentService;
    
    public StudentController() {
        this.studentService = new StudentService();
    }
    
    public void createStudent(String firstName, String lastName, Date birthDate,
                             String phone, String address, String gender, String cin,
                             String level, Date enrollDate, String studentCode) {
        try {
            Student student = new Student(0, firstName, lastName, birthDate,
                                         phone, address, gender, cin,
                                         level, enrollDate, studentCode);
            studentService.addStudent(student);
            System.out.println("Etudiant créé avec succès!");
        } catch (Exception e) {
            System.out.println("Erreur: " + e.getMessage());
        }
    }
    
    public void displayStudent(int id) {
        Student student = studentService.getStudent(id);
        if (student != null) {
            System.out.println(student);
        } else {
            System.out.println("Etudiant introuvable!");
        }
    }
    
    public void displayAllStudents() {
        List<Student> students = studentService.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("Aucun étudiant trouvé.");
        } else {
            students.forEach(System.out::println);
        }
    }
    
    public void deleteStudent(int id) {
        try {
            studentService.deleteStudent(id);
            System.out.println("Etudiant supprimé avec succès!");
        } catch (Exception e) {
            System.out.println("Erreur: " + e.getMessage());
        }
    }
}
