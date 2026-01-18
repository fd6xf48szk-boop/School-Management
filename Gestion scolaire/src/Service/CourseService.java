package Service;

import Model.Course;
import DAO.CourseDAO;
import java.util.List;

public class CourseService {
    private CourseDAO courseDao;
    
    public CourseService() {
        this.courseDao = new CourseDAO();
    }
    
    public void addCourse(Course course) {
        courseDao.create(course);
    }
    
    public Course getCourse(int id) {
        return courseDao.read(id);
    }
    
    public void updateCourse(Course course) {
        courseDao.update(course);
    }
    
    public void deleteCourse(int id) {
        courseDao.delete(id);
    }
    
    public List<Course> getAllCourses() {
        return courseDao.findAll();
    }
}
