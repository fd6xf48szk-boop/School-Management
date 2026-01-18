package Model;

public class Level {
    private int id;
    private String label;
    
    public Level() {}
    
    public Level(int id, String label) {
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
               │     LEVEL BADGE                     │
               ├─────────────────────────────────────┤
               │ ID        : %d
               │ Label     : %s
               └─────────────────────────────────────┘
               """.formatted(getId(), getLabel());
    }
}