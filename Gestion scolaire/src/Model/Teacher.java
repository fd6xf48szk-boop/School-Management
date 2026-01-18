package Model;

import java.util.Date;
import java.util.ArrayList;
import java.util.List;

public class Teacher extends Person {
    private List<String> subjects;
    private Date hireDate;
    
    public Teacher() {
        super();
        this.subjects = new ArrayList<>();
    }
    
    public Teacher(int id, String firstName, String lastName, Date birthDate,
                   String phone, String address, String gender, String cin,
                   List<String> subjects, Date hireDate) {
        super(id, firstName, lastName, birthDate, phone, address, gender, cin);
        this.subjects = subjects != null ? subjects : new ArrayList<>();
        this.hireDate = hireDate;
    }
    
    // Getters et Setters
    public List<String> getSubjects() { return subjects; }
    public void setSubjects(List<String> subjects) { this.subjects = subjects; }
    
    public Date getHireDate() { return hireDate; }
    public void setHireDate(Date hireDate) { this.hireDate = hireDate; }
    
    public void addSubject(String subject) {
        if (!this.subjects.contains(subject)) {
            this.subjects.add(subject);
        }
    }
    
    @Override
    public String toString() {
        return """
               ┌─────────────────────────────────────┐
               │     TEACHER BADGE                   │
               ├─────────────────────────────────────┤
               │  ID        : %d
               │  Name      : %s %s
               │  Phone     : %s
               │  Subjects  : %s
               │  HireDate  : %s
               └─────────────────────────────────────┘
               """.formatted(
                   getId(),
                   getFirstName(),
                   getLastName(),
                   getPhone() != null ? getPhone() : "N/A",
                   subjects.isEmpty() ? "None" : String.join(", ", subjects),
                   getHireDate() != null ? getHireDate().toString() : "N/A"
               );
    }
}