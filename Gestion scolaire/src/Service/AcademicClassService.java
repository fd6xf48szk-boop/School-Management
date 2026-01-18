package Service;

import Model.AcademicClass;
import DAO.AcademicClassDAO;
import java.util.List;

public class AcademicClassService {
    private AcademicClassDAO academicClassDao;
    
    public AcademicClassService() {
        this.academicClassDao = new AcademicClassDAO();
    }
    
    public void addAcademicClass(AcademicClass academicClass) {
        academicClassDao.create(academicClass);
    }
    
    public AcademicClass getAcademicClass(int id) {
        return academicClassDao.read(id);
    }
    
    public void updateAcademicClass(AcademicClass academicClass) {
        academicClassDao.update(academicClass);
    }
    
    public void deleteAcademicClass(int id) {
        academicClassDao.delete(id);
    }
    
    public List<AcademicClass> getAllAcademicClasses() {
        return academicClassDao.findAll();
    }
}
