package Model;

import java.util.Date;

public class Staff extends Person {
    private Date hireDate;
    private String role;
    
    public Staff() {
        super();
    }
    
    public Staff(int id, String firstName, String lastName, Date birthDate,
                 String phone, String address, String gender, String cin,
                 Date hireDate, String role) {
        super(id, firstName, lastName, birthDate, phone, address, gender, cin);
        this.hireDate = hireDate;
        this.role = role;
    }
    
    // Getters et Setters
    public Date getHireDate() { return hireDate; }
    public void setHireDate(Date hireDate) { this.hireDate = hireDate; }
    
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    
    @Override
    public String toString() {
        return """
               ┌─────────────────────────────────────┐
               │     STAFF BADGE                     │
               ├─────────────────────────────────────┤
               │  ID        : %d
               │  Name      : %s %s
               │  Phone     : %s
               │  Role      : %s
               │  HireDate  : %s
               └─────────────────────────────────────┘
               """.formatted(
                   getId(),
                   getFirstName(),
                   getLastName(),
                   getPhone() != null ? getPhone() : "N/A",
                   getRole() != null ? getRole() : "N/A",
                   getHireDate() != null ? getHireDate().toString() : "N/A"
               );
    }
}