package Controller;



import Model.Parent;
import Service.ParentService;
import java.util.List;
import java.util.Date;

public class ParentController {
    private ParentService parentService;
    
    public ParentController() {
        this.parentService = new ParentService();
    }
    
    public void createParent(String firstName, String lastName, Date birthDate,
                            String phone, String address, String gender, 
                            String cin, String specialty) {
        try {
           Parent parent =new Parent(0, firstName, lastName, null, phone, address, gender, cin, specialty);
            parentService.addParent(parent);
            System.out.println("Parent créé avec succès!");
        } catch (Exception e) {
            System.out.println("Erreur: " + e.getMessage());
        }
    }
    
    public void displayParent(int id) {
        Parent parent = parentService.getParent(id);
        if (parent != null) {
            System.out.println(parent);
        } else {
            System.out.println("Parent introuvable!");
        }
    }
    
    public void displayAllParents() {
        List<Parent> parents = parentService.getAllParents();
        if (parents.isEmpty()) {
            System.out.println("Aucun parent trouvé.");
        } else {
            parents.forEach(System.out::println);
        }
    }
    
    public void deleteParent(int id) {
        try {
            parentService.deleteParent(id);
            System.out.println("Parent supprimé avec succès!");
        } catch (Exception e) {
            System.out.println("Erreur: " + e.getMessage());
        }
    }
}
