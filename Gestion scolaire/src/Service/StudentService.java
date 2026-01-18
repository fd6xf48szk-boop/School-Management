package Service;

import Model.Student;
import DAO.StudentDAO;
import java.util.List;

public class StudentService {
    private StudentDAO studentDao;
    
    public StudentService() {
        this.studentDao = new StudentDAO();
    }
    
    public void addStudent(Student student) {
        studentDao.create(student);
    }
    
    public Student getStudent(int id) {
        return studentDao.read(id);
    }
    
    public void updateStudent(Student student) {
        studentDao.update(student);
    }
    
    public void deleteStudent(int id) {
        studentDao.delete(id);
    }
    
    public List<Student> getAllStudents() {
        return studentDao.findAll();
    }
    
    public Student findStudentByEmail(String email) {
        return studentDao.findByEmail(email);
    }
}
