package Controller;



import Service.CourseService;
import Model.*;
import java.util.List;
import java.util.Date;

public class CourseController {
    private CourseService courseService;
    
    public CourseController() {
        this.courseService = new CourseService();
    }
    
    public void createCourse(Classroom classroom, Group group, String classLevel,
                            Date date, Date startDate, Date endDate,
                            Teacher teacher, String subject) {
        try {
            Course course = new Course(0, classroom, group, classLevel,
                                      date, startDate, endDate, teacher, subject);
            courseService.addCourse(course);
            System.out.println("Cours créé avec succès!");
        } catch (Exception e) {
            System.out.println("Erreur: " + e.getMessage());
        }
    }
    
    public void displayCourse(int id) {
        Course course = courseService.getCourse(id);
        if (course != null) {
            System.out.println(course);
        } else {
            System.out.println("Cours introuvable!");
        }
    }
    
    public void displayAllCourses() {
        List<Course> courses = courseService.getAllCourses();
        if (courses.isEmpty()) {
            System.out.println("Aucun cours trouvé.");
        } else {
            courses.forEach(System.out::println);
        }
    }
    
    public void deleteCourse(int id) {
        try {
            courseService.deleteCourse(id);
            System.out.println("Cours supprimé avec succès!");
        } catch (Exception e) {
            System.out.println("Erreur: " + e.getMessage());
        }
    }
}
