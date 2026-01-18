package Controller;


import Model.Subject;
import Service.SubjectService;
import java.util.List;

public class SubjectController {
    private SubjectService subjectService;
    
    public SubjectController() {
        this.subjectService = new SubjectService();
    }
    
    public void createSubject(String label) {
        try {
            Subject subject = new Subject(0, label);
            subjectService.addSubject(subject);
            System.out.println("Sujet créé avec succès!");
        } catch (Exception e) {
            System.out.println("Erreur: " + e.getMessage());
        }
    }
    
    public void displaySubject(int id) {
        Subject subject = subjectService.getSubject(id);
        if (subject != null) {
            System.out.println(subject);
        } else {
            System.out.println("Aucun sujet trouvé!");
        }
    }
    
    public void displayAllSubjects() {
        List<Subject> subjects = subjectService.getAllSubjects();
        if (subjects.isEmpty()) {
            System.out.println("Aucun sujet trouvé.");
        } else {
            subjects.forEach(System.out::println);
        }
    }
    
    public void deleteSubject(int id) {
        try {
            subjectService.deleteSubject(id);
            System.out.println("Sujet supprimé avec succès!");
        } catch (Exception e) {
            System.out.println("Erreur: " + e.getMessage());
        }
    }
}
