package Controller;

import Model.AcademicClass;
import Service.AcademicClassService;
import java.util.List;

public class AcademicClassController {
    private AcademicClassService academicClassService;
    
    public AcademicClassController() {
        this.academicClassService = new AcademicClassService();
    }
    
    public void createAcademicClass(String academicLevel) {
        try {
            AcademicClass academicClass = new AcademicClass(0, academicLevel);
            academicClassService.addAcademicClass(academicClass);
            System.out.println("Classe trouvé avec succès!");
        } catch (Exception e) {
            System.out.println("Erreur: " + e.getMessage());
        }
    }
    
    public void displayAcademicClass(int id) {
        AcademicClass academicClass = academicClassService.getAcademicClass(id);
        if (academicClass != null) {
            System.out.println(academicClass);
        } else {
            System.out.println("Classe introuvable!");
        }
    }
    
    public void displayAllAcademicClasses() {
        List<AcademicClass> classes = academicClassService.getAllAcademicClasses();
        if (classes.isEmpty()) {
            System.out.println("Aucune classe trouvé.");
        } else {
            classes.forEach(System.out::println);
        }
    }
    
    public void deleteAcademicClass(int id) {
        try {
            academicClassService.deleteAcademicClass(id);
            System.out.println("Classe supprimé avec succès!");
        } catch (Exception e) {
            System.out.println("Erreur: " + e.getMessage());
        }
    }
}