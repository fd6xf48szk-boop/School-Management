package Service;

import Model.Group;
import Model.Student;
import DAO.GroupDAO;
import DAO.StudentDAO;
import java.util.List;

public class GroupService {
    private GroupDAO groupDao;
    private StudentDAO studentDao;
    
    public GroupService() {
        this.groupDao = new GroupDAO();
        this.studentDao = new StudentDAO();
    }
    
    public void addGroup(Group group) {
        groupDao.create(group);
    }
    
    public Group getGroup(int id) {
        return groupDao.read(id);
    }
    
    public void updateGroup(Group group) {
        groupDao.update(group);
    }
    
    public void deleteGroup(int id) {
        groupDao.delete(id);
    }
    
    public List<Group> getAllGroups() {
        return groupDao.findAll();
    }
    
    public void addStudentToGroup(int groupId, int studentId) {
        Group group = groupDao.read(groupId);
        Student student = studentDao.read(studentId);
        if (group != null && student != null) {
            group.addStudent(student);
            groupDao.update(group);
        }
    }
    
    public void removeStudentFromGroup(int groupId, int studentId) {
        Group group = groupDao.read(groupId);
        Student student = studentDao.read(studentId);
        if (group != null && student != null) {
            group.removeStudent(student);
            groupDao.update(group);
        }
    }
}