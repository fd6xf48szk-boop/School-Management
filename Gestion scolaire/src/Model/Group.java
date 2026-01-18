package Model;

import java.util.ArrayList;
import java.util.List;

public class Group {
    private int id;
    private String label;
    private String level;
    private int capacity;
    private List<Student> students;
    
    public Group() {
        this.students = new ArrayList<>();
    }
    
    public Group(int id, String label, String level, int capacity) {
        this.id = id;
        this.label = label;
        this.level = level;
        this.capacity = capacity;
        this.students = new ArrayList<>();
    }
    
    // Getters et Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getLabel() { return label; }
    public void setLabel(String label) { this.label = label; }
    
    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }
    
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    
    public List<Student> getStudents() { return students; }
    public void setStudents(List<Student> students) { this.students = students; }
    
    public void addStudent(Student student) {
        if (students.size() < capacity) {
            this.students.add(student);
        } else {
            throw new IllegalStateException("Group is full");
        }
    }
    
    public void removeStudent(Student student) {
        this.students.remove(student);
    }
    
    @Override
    public String toString() {
        return """
               ┌─────────────────────────────────────┐
               │     GROUP BADGE                     │
               ├─────────────────────────────────────┤
               │ ID        : %d
               │ Label     : %s
               │ Level     : %s
               │ Students  : %d/%d
               └─────────────────────────────────────┘
               """.formatted(getId(), getLabel(), getLevel(), 
                           students.size(), getCapacity());
    }
}