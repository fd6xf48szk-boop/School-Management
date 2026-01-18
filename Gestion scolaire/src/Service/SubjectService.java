package Service;

import Model.Subject;
import DAO.SubjectDAO;
import java.util.List;

public class SubjectService {
    private SubjectDAO subjectDao;
    
    public SubjectService() {
        this.subjectDao = new SubjectDAO();
    }
    
    public void addSubject(Subject subject) {
        subjectDao.create(subject);
    }
    
    public Subject getSubject(int id) {
        return subjectDao.read(id);
    }
    
    public void updateSubject(Subject subject) {
        subjectDao.update(subject);
    }
    
    public void deleteSubject(int id) {
        subjectDao.delete(id);
    }
    
    public List<Subject> getAllSubjects() {
        return subjectDao.findAll();
    }
    
    public Subject findSubjectByLabel(String label) {
        return subjectDao.findByLabel(label);
    }
}