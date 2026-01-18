package Model;

import java.util.Date;

public class Course {
    private int id;
    private Classroom classroom;
    private Group group;
    private String classLevel;
    private Date date;
    private Date startDate;
    private Date endDate;
    private Teacher teacher;
    private String subject;
    
    public Course() {}
    
    public Course(int id, Classroom classroom, Group group, String classLevel,
                  Date date, Date startDate, Date endDate, Teacher teacher, String subject) {
        this.id = id;
        this.classroom = classroom;
        this.group = group;
        this.classLevel = classLevel;
        this.date = date;
        this.startDate = startDate;
        this.endDate = endDate;
        this.teacher = teacher;
        this.subject = subject;
    }
    
    // Getters et Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public Classroom getClassroom() { return classroom; }
    public void setClassroom(Classroom classroom) { this.classroom = classroom; }
    
    public Group getGroup() { return group; }
    public void setGroup(Group group) { this.group = group; }
    
    public String getClassLevel() { return classLevel; }
    public void setClassLevel(String classLevel) { this.classLevel = classLevel; }
    
    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }
    
    public Date getStartDate() { return startDate; }
    public void setStartDate(Date startDate) { this.startDate = startDate; }
    
    public Date getEndDate() { return endDate; }
    public void setEndDate(Date endDate) { this.endDate = endDate; }
    
    public Teacher getTeacher() { return teacher; }
    public void setTeacher(Teacher teacher) { this.teacher = teacher; }
    
    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }
    
    @Override
    public String toString() {
        String teacherName = teacher != null ? 
            teacher.getFirstName() + " " + teacher.getLastName() : "N/A";
        String groupLabel = group != null ? group.getLabel() : "N/A";
        String classroomLabel = classroom != null ? classroom.getLabel() : "N/A";
        
        return """
               ┌─────────────────────────────────────┐
               │    COURSE BADGE                     │
               ├─────────────────────────────────────┤
               │ ID        : %d
               │ Subject   : %s
               │ Teacher   : %s
               │ Group     : %s
               │ Classroom : %s
               │ Date      : %s
               └─────────────────────────────────────┘
               """.formatted(
                   getId(),
                   getSubject() != null ? getSubject() : "N/A",
                   teacherName,
                   groupLabel,
                   classroomLabel,
                   getDate() != null ? getDate().toString() : "N/A"
               );
    }
}