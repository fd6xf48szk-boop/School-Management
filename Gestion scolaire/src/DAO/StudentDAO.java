package DAO;

import Model.Student;
import java.util.*;

public class StudentDAO implements IDAO<Student> {
    private Map<Integer, Student> students = new HashMap<>();
    private int currentId = 1;
    
    @Override
    public void create(Student student) {
        student.setId(currentId++);
        students.put(student.getId(), student);
    }
    
    @Override
    public Student read(int id) {
        return students.get(id);
    }
    
    @Override
    public void update(Student student) {
        if (students.containsKey(student.getId())) {
            students.put(student.getId(), student);
        }
    }
    
    @Override
    public void delete(int id) {
        students.remove(id);
    }
    
    @Override
    public List<Student> findAll() {
        return new ArrayList<>(students.values());
    }
    
    public Student findByEmail(String email) {
        for (Student student : students.values()) {
            if (student.getPhone() != null && student.getPhone().equals(email)) {
                return student;
            }
        }
        return null;
    }
    
    public Student findByStudentCode(String studentCode) {
        for (Student student : students.values()) {
            if (student.getStudentCode().equals(studentCode)) {
                return student;
            }
        }
        return null;
    }
}
