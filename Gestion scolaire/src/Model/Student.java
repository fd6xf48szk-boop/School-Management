package Model;

import java.util.Date;

public class Student extends Person {
    private String level;
    private Date enrollDate;
    private String studentCode;
    
    public Student() {
        super();
    }
    
    public Student(int id, String firstName, String lastName, Date birthDate,
                   String phone, String address, String gender, String cin,
                   String level, Date enrollDate, String studentCode) {
        super(id, firstName, lastName, birthDate, phone, address, gender, cin);
        this.level = level;
        this.enrollDate = enrollDate;
        this.studentCode = studentCode;
    }
    
    // Getters et Setters
    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }
    
    public Date getEnrollDate() { return enrollDate; }
    public void setEnrollDate(Date enrollDate) { this.enrollDate = enrollDate; }
    
    public String getStudentCode() { return studentCode; }
    public void setStudentCode(String studentCode) { this.studentCode = studentCode; }
    
    @Override
    public String toString() {
        return """
               ┌─────────────────────────────────────┐
               │  STUDENT BADGE                    │
               ├─────────────────────────────────────┤
               │  ID        : %d
               │  Name      : %s %s
               │  Phone     : %s
               │  Address   : %s
               │  Level     : %s
               │  Code      : %s
               └─────────────────────────────────────┘
               """.formatted(
                   getId(),
                   getFirstName(),
                   getLastName(),
                   getPhone() != null ? getPhone() : "N/A",
                   getAddress() != null ? getAddress() : "N/A",
                   getLevel(),
                   getStudentCode()
               );
    }
}