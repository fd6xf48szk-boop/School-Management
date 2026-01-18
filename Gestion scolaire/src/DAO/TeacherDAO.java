package DAO;

import Model.Teacher;
import java.util.*;

public class TeacherDAO implements IDAO<Teacher> {
    private Map<Integer, Teacher> teachers = new HashMap<>();
    private int currentId = 1;
    
    @Override
    public void create(Teacher teacher) {
        teacher.setId(currentId++);
        teachers.put(teacher.getId(), teacher);
    }
    
    @Override
    public Teacher read(int id) {
        return teachers.get(id);
    }
    
    @Override
    public void update(Teacher teacher) {
        if (teachers.containsKey(teacher.getId())) {
            teachers.put(teacher.getId(), teacher);
        }
    }
    
    @Override
    public void delete(int id) {
        teachers.remove(id);
    }
    
    @Override
    public List<Teacher> findAll() {
        return new ArrayList<>(teachers.values());
    }
    
    public Teacher findByCin(String cin) {
        for (Teacher teacher : teachers.values()) {
            if (teacher.getCin().equals(cin)) {
                return teacher;
            }
        }
        return null;
    }
    
    public List<Teacher> findBySubject(String subject) {
        List<Teacher> result = new ArrayList<>();
        for (Teacher teacher : teachers.values()) {
            if (teacher.getSubjects().contains(subject)) {
                result.add(teacher);
            }
        }
        return result;
    }
}