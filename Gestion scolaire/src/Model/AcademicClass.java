package Model;

public class AcademicClass {
    private int id;
    private String academicLevel;
    
    public AcademicClass() {}
    
    public AcademicClass(int id, String academicLevel) {
        this.id = id;
        this.academicLevel = academicLevel;
    }
    
    // Getters et Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getAcademicLevel() { return academicLevel; }
    public void setAcademicLevel(String academicLevel) { 
        this.academicLevel = academicLevel; 
    }
    
    @Override
    public String toString() {
        return """
               ┌─────────────────────────────────────┐
               │ 🎓 ACADEMIC CLASS BADGE             │
               ├─────────────────────────────────────┤
               │ ID        : %d
               │ Level     : %s
               └─────────────────────────────────────┘
               """.formatted(getId(), getAcademicLevel());
    }
}
