package Model;

public class Subject {
    private int id;
    private String label;
    
    public Subject() {}
    
    public Subject(int id, String label) {
        this.id = id;
        this.label = label;
    }
    
    // Getters et Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getLabel() { return label; }
    public void setLabel(String label) { this.label = label; }
    
    @Override
    public String toString() {
        return """
               ┌─────────────────────────────────────┐
               │    SUBJECT BADGE                    │
               ├─────────────────────────────────────┤
               │  ID        : %d
               │  Label     : %s
               └─────────────────────────────────────┘
               """.formatted(getId(), getLabel());
    }
}
