package Controller;

import Model.Classroom;
import Service.ClassroomService;
import java.util.List;

public class ClassroomController {
    private ClassroomService classroomService;
    
    public ClassroomController() {
        this.classroomService = new ClassroomService();
    }
    
    public void createClassroom(String label, int capacity) {
        try {
            Classroom classroom = new Classroom(0, label, capacity);
            classroomService.addClassroom(classroom);
            System.out.println("Classe créé avec succès!");
        } catch (Exception e) {
            System.out.println("Erreur: " + e.getMessage());
        }
    }
    
    public void displayClassroom(int id) {
        Classroom classroom = classroomService.getClassroom(id);
        if (classroom != null) {
            System.out.println(classroom);
        } else {
            System.out.println("Classe introuvable!");
        }
    }
    
    public void displayAllClassrooms() {
        List<Classroom> classrooms = classroomService.getAllClassrooms();
        if (classrooms.isEmpty()) {
            System.out.println("Aucune classe trouvé.");
        } else {
            classrooms.forEach(System.out::println);
        }
    }
    
    public void deleteClassroom(int id) {
        try {
            classroomService.deleteClassroom(id);
            System.out.println("Classe supprimé avec succès!");
        } catch (Exception e) {
            System.out.println("Erreur: " + e.getMessage());
        }
    }
}
