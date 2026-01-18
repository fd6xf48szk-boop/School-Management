package DAO;

import Model.Subject;
import java.util.*;

public class SubjectDAO implements IDAO<Subject> {
    private Map<Integer, Subject> subjects = new HashMap<>();
    private int currentId = 1;
    
    @Override
    public void create(Subject subject) {
        subject.setId(currentId++);
        subjects.put(subject.getId(), subject);
    }
    
    @Override
    public Subject read(int id) {
        return subjects.get(id);
    }
    
    @Override
    public void update(Subject subject) {
        if (subjects.containsKey(subject.getId())) {
            subjects.put(subject.getId(), subject);
        }
    }
    
    @Override
    public void delete(int id) {
        subjects.remove(id);
    }
    
    @Override
    public List<Subject> findAll() {
        return new ArrayList<>(subjects.values());
    }
    
    public Subject findByLabel(String label) {
        for (Subject subject : subjects.values()) {
            if (subject.getLabel().equalsIgnoreCase(label)) {
                return subject;
            }
        }
        return null;
    }
}