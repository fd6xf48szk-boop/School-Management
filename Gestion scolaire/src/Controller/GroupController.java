package Controller;

import Model.Group;
import Service.GroupService;
import java.util.List;

public class GroupController {
    private GroupService groupService;
    
    public GroupController() {
        this.groupService = new GroupService();
    }
    
    public void createGroup(String label, String level, int capacity) {
        try {
            Group group = new Group(0, label, level, capacity);
            groupService.addGroup(group);
            System.out.println("Groupe créé avec succès!");
        } catch (Exception e) {
            System.out.println("Erreur: " + e.getMessage());
        }
    }
    
    public void displayGroup(int id) {
        Group group = groupService.getGroup(id);
        if (group != null) {
            System.out.println(group);
        } else {
            System.out.println("Groupe introuvable!");
        }
    }
    
    public void displayAllGroups() {
        List<Group> groups = groupService.getAllGroups();
        if (groups.isEmpty()) {
            System.out.println("Aucun groupe trouvé.");
        } else {
            groups.forEach(System.out::println);
        }
    }
    
    public void addStudentToGroup(int groupId, int studentId) {
        try {
            groupService.addStudentToGroup(groupId, studentId);
            System.out.println("Etudiant ajouté avec succès!");
        } catch (Exception e) {
            System.out.println("Erreur: " + e.getMessage());
        }
    }
    
    public void deleteGroup(int id) {
        try {
            groupService.deleteGroup(id);
            System.out.println("Groupe supprimé avec succès!");
        } catch (Exception e) {
            System.out.println("Erreur: " + e.getMessage());
        }
    }
}