package Service;

import Model.Classroom;
import DAO.ClassroomDAO;
import java.util.List;

public class ClassroomService {
    private ClassroomDAO classroomDao;
    
    public ClassroomService() {
        this.classroomDao = new ClassroomDAO();
    }
    
    public void addClassroom(Classroom classroom) {
        classroomDao.create(classroom);
    }
    
    public Classroom getClassroom(int id) {
        return classroomDao.read(id);
    }
    
    public void updateClassroom(Classroom classroom) {
        classroomDao.update(classroom);
    }
    
    public void deleteClassroom(int id) {
        classroomDao.delete(id);
    }
    
    public List<Classroom> getAllClassrooms() {
        return classroomDao.findAll();
    }
}
