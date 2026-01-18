package Service;

import Model.Staff;
import DAO.StaffDAO;
import java.util.List;

public class StaffService {
    private StaffDAO staffDao;
    
    public StaffService() {
        this.staffDao = new StaffDAO();
    }
    
    public void addStaff(Staff staff) {
        staffDao.create(staff);
    }
    
    public Staff getStaff(int id) {
        return staffDao.read(id);
    }
    
    public void updateStaff(Staff staff) {
        staffDao.update(staff);
    }
    
    public void deleteStaff(int id) {
        staffDao.delete(id);
    }
    
    public List<Staff> getAllStaff() {
        return staffDao.findAll();
    }
    
    public List<Staff> getStaffByRole(String role) {
        return staffDao.findByRole(role);
    }
}