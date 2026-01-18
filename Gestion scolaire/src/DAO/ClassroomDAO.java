package DAO;

import Model.Classroom;
import java.util.*;

public class ClassroomDAO implements IDAO<Classroom> {
    private Map<Integer, Classroom> classrooms = new HashMap<>();
    private int currentId = 1;
    
    @Override
    public void create(Classroom classroom) {
        classroom.setId(currentId++);
        classrooms.put(classroom.getId(), classroom);
    }
    
    @Override
    public Classroom read(int id) {
        return classrooms.get(id);
    }
    
    @Override
    public void update(Classroom classroom) {
        if (classrooms.containsKey(classroom.getId())) {
            classrooms.put(classroom.getId(), classroom);
        }
    }
    
    @Override
    public void delete(int id) {
        classrooms.remove(id);
    }
    
    @Override
    public List<Classroom> findAll() {
        return new ArrayList<>(classrooms.values());
    }
    
    public Classroom findByLabel(String label) {
        for (Classroom classroom : classrooms.values()) {
            if (classroom.getLabel().equals(label)) {
                return classroom;
            }
        }
        return null;
    }
    
    public List<Classroom> findByMinCapacity(int minCapacity) {
        List<Classroom> result = new ArrayList<>();
        for (Classroom classroom : classrooms.values()) {
            if (classroom.getCapacity() >= minCapacity) {
                result.add(classroom);
            }
        }
        return result;
    }
}