package Service;

import Model.Parent;
import Model.Student;
import DAO.ParentDAO;
import java.util.List;

public class ParentService {
    private ParentDAO parentDao;
    
    public ParentService() {
        this.parentDao = new ParentDAO();
    }
    
    public void addParent(Parent parent) {
        parentDao.create(parent);
    }
    
    public Parent getParent(int id) {
        return parentDao.read(id);
    }
    
    public void updateParent(Parent parent) {
        parentDao.update(parent);
    }
    
    public void deleteParent(int id) {
        parentDao.delete(id);
    }
    
    public List<Parent> getAllParents() {
        return parentDao.findAll();
    }
    
    public void addStudentToParent(int parentId, Student student) {
        Parent parent = parentDao.read(parentId);
        if (parent != null) {
            parent.addStudent(student);
            parentDao.update(parent);
        }
    }
}