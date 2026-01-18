package Controller;


import Model.Teacher;
import Service.TeacherService;
import java.util.List;
import java.util.Date;

public class TeacherController {
    private TeacherService teacherService;
    
    public TeacherController() {
        this.teacherService = new TeacherService();
    }
    
    public void createTeacher(String firstName, String lastName, Date birthDate,
                             String phone, String address, String gender, String cin,
                             List<String> subjects, Date hireDate) {
        try {
            Teacher teacher = new Teacher(0, firstName, lastName, birthDate,
                                         phone, address, gender, cin,
                                         subjects, hireDate);
            teacherService.addTeacher(teacher);
            System.out.println("Enseignant créé avec succès!");
        } catch (Exception e) {
            System.out.println("Erreur: " + e.getMessage());
        }
    }
    
    public void displayTeacher(int id) {
        Teacher teacher = teacherService.getTeacher(id);
        if (teacher != null) {
            System.out.println(teacher);
        } else {
            System.out.println("Enseigant introuvable!");
        }
    }
    
    public void displayAllTeachers() {
        List<Teacher> teachers = teacherService.getAllTeachers();
        if (teachers.isEmpty()) {
            System.out.println("Aucun enseignant introuvable.");
        } else {
            teachers.forEach(System.out::println);
        }
    }
    
    public void deleteTeacher(int id) {
        try {
            teacherService.deleteTeacher(id);
            System.out.println("Enseignant supprimé avec succès!");
        } catch (Exception e) {
            System.out.println("Erreur: " + e.getMessage());
        }
    }
}
