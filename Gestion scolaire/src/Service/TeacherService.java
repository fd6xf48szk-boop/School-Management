package Service;


import Model.Teacher;
import DAO.TeacherDAO;

import java.util.List;

public class TeacherService {
    private TeacherDAO teacherDao;
    
    public TeacherService() {
        this.teacherDao = new TeacherDAO();
    }
    
    public void addTeacher(Teacher teacher) {
        teacherDao.create(teacher);
    }
    
    public Teacher getTeacher(int id) {
        return teacherDao.read(id);
    }
    
    public void updateTeacher(Teacher teacher) {
        teacherDao.update(teacher);
    }
    
    public void deleteTeacher(int id) {
        teacherDao.delete(id);
    }
    
    public List<Teacher> getAllTeachers() {
        return teacherDao.findAll();
    }
}
