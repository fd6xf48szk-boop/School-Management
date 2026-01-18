package Controller;

import Model.Staff;
import Service.StaffService;
import java.util.List;
import java.util.Date;

public class StaffController {
    private StaffService staffService;
    
    public StaffController() {
        this.staffService = new StaffService();
    }
    
    public void createStaff(String firstName, String lastName, Date birthDate,
                           String phone, String address, String gender,
                           String cin, Date hireDate, String role) {
        try {
            Staff staff = new Staff(0, firstName, lastName, birthDate,
                                   phone, address, gender, cin, hireDate, role);
            staffService.addStaff(staff);
            System.out.println("Staff créé avec succès!");
        } catch (Exception e) {
            System.out.println("Erreur: " + e.getMessage());
        }
    }
    
    public void displayStaff(int id) {
        Staff staff = staffService.getStaff(id);
        if (staff != null) {
            System.out.println(staff);
        } else {
            System.out.println("Staff introuvable!");
        }
    }
    
    public void displayAllStaff() {
        List<Staff> staffList = staffService.getAllStaff();
        if (staffList.isEmpty()) {
            System.out.println("Aucun staff trouvé.");
        } else {
            staffList.forEach(System.out::println);
        }
    }
    
    public void displayStaffByRole(String role) {
        List<Staff> staffList = staffService.getStaffByRole(role);
        if (staffList.isEmpty()) {
            System.out.println("Aucun staff trouvé pour ce role: " + role);
        } else {
            System.out.println("\n=== STAFF POUR LE ROLE: " + role + " ===");
            staffList.forEach(System.out::println);
        }
    }
    
    public void deleteStaff(int id) {
        try {
            staffService.deleteStaff(id);
            System.out.println("Staff supprimé avec succès!");
        } catch (Exception e) {
            System.out.println("Erreur: " + e.getMessage());
        }
    }
}
