import java.util.Date;
import java.util.Arrays;
import Controller.*;

public class App {
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║    SYSTÈME DE GESTION SCOLAIRE         ║");
        System.out.println("╚════════════════════════════════════════╝\n");
   
        StudentController studentController = new StudentController();
        GroupController groupController = new GroupController();
        TeacherController teacherController = new TeacherController();
        ClassroomController classroomController = new ClassroomController();
        LevelController levelController = new LevelController();
        SubjectController subjectController = new SubjectController();

        levelController.createLevel("Licence 1");
        levelController.createLevel("Master 1");
        levelController.displayAllLevels();
        
        
        subjectController.createSubject("Mathématiques");
        subjectController.createSubject("Informatique");
        subjectController.displayAllSubjects();
 
        classroomController.createClassroom("Salle A101", 30);
        classroomController.createClassroom("Amphi B", 100);
        classroomController.displayAllClassrooms();
    
        
        groupController.createGroup("Groupe A", "Licence 1", 25);
        groupController.createGroup("Groupe B", "Master 1", 20);
        groupController.displayAllGroups();
        

        Date birthDate1 = new Date(100, 5, 15);
        Date enrollDate1 = new Date(123, 8, 1);
        
        studentController.createStudent(
            "Ahmed", "Alami", birthDate1,
            "0612345678", "Casablanca", "M", "AB123456",
            "Licence 1", enrollDate1, "STD001"
        );
        
        Date birthDate2 = new Date(101, 3, 20);
        Date enrollDate2 = new Date(123, 8, 1);
        
        studentController.createStudent(
            "Fatima", "Bennis", birthDate2,
            "0623456789", "Rabat", "F", "CD789012",
            "Master 1", enrollDate2, "STD002"
        );
        
        studentController.displayAllStudents();
        

        groupController.addStudentToGroup(1, 1);
        groupController.addStudentToGroup(2, 2);
        System.out.println("\n=== GROUP 1 ===");
        groupController.displayGroup(1);
   

        Date teacherBirth = new Date(80, 2, 10);
        Date hireDate = new Date(110, 8, 1);
        
        teacherController.createTeacher(
            "Mohammed", "Tazi", teacherBirth,
            "0634567890", "Marrakech", "M", "EF345678",
            Arrays.asList("Mathématiques", "Statistiques"), hireDate
        );
        
        teacherController.displayAllTeachers();
        
        
        // TESTS DE RECHERCHE
        System.out.println("\n Étudiant ID=1:");
        studentController.displayStudent(1);
        
        System.out.println("\n Groupe ID=1:");
        groupController.displayGroup(1);
        
        System.out.println("\n Salle ID=1:");
        classroomController.displayClassroom(1);
        
        
        // SUPPRESSION
        System.out.println("\n Suppression niveau ID=2:");
        levelController.deleteLevel(2);
        levelController.displayAllLevels();

    }
}