package Model;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

public class Parent extends Person {
    private String specialty;
    private List<Student> students;
    
    public Parent() {
        super();
        this.students = new ArrayList<>();
    }


    public Parent(int id, String firstName, String lastName, Date birthDate, String phone, String adrdress, String gender, String cin, String speciality){
        super(id, firstName, lastName, birthDate, phone, adrdress, gender, cin);
        this.students= new ArrayList<>();
        this.specialty= speciality;
    }
 
    
    // Getters et Setters
    public String getSpecialty() { return specialty; }
    public void setSpecialty(String specialty) { this.specialty = specialty; }
    
    public List<Student> getStudents() { return students; }
    public void setStudents(List<Student> students) { this.students = students; }
    
    public void addStudent(Student student) {
        if (!this.students.contains(student)) {
            this.students.add(student);
        }
    }
    
    @Override
    public String toString() {
        return """
               ┌─────────────────────────────────────┐
               │     PARENT BADGE                    │
               ├─────────────────────────────────────┤
               │  ID        : %d
               │  Name      : %s %s
               │  Phone     : %s
               │  Specialty : %s
               │  Students  : %d
               └─────────────────────────────────────┘
               """.formatted(
                   getId(),
                   getFirstName(),
                   getLastName(),
                   getPhone() != null ? getPhone() : "N/A",
                   getSpecialty() != null ? getSpecialty() : "N/A",
                   students.size()
               );
    }
}