package Model;

public class Classroom {
    private int id;
    private String label;
    private int capacity;
    
    public Classroom() {}
    
    public Classroom(int id, String label, int capacity) {
        this.id = id;
        this.label = label;
        this.capacity = capacity;
    }
    
    // Getters et Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getLabel() { return label; }
    public void setLabel(String label) { this.label = label; }
    
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    
    @Override
    public String toString() {
        return """
               ┌─────────────────────────────────────┐
               │  CLASSROOM BADGE                    │
               ├─────────────────────────────────────┤
               │ ID        : %d                      │
               │ Label     : %s                      │
               │ Capacity  : %d                      │
               └─────────────────────────────────────┘
               """.formatted(getId(), getLabel(), getCapacity());
    }
}