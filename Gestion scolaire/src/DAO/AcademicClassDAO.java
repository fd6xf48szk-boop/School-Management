package DAO;

import Model.AcademicClass;
import java.util.*;

public class AcademicClassDAO implements IDAO<AcademicClass> {
    private Map<Integer, AcademicClass> academicClasses = new HashMap<>();
    private int currentId = 1;
    
    @Override
    public void create(AcademicClass academicClass) {
        academicClass.setId(currentId++);
        academicClasses.put(academicClass.getId(), academicClass);
    }
    
    @Override
    public AcademicClass read(int id) {
        return academicClasses.get(id);
    }
    
    @Override
    public void update(AcademicClass academicClass) {
        if (academicClasses.containsKey(academicClass.getId())) {
            academicClasses.put(academicClass.getId(), academicClass);
        }
    }
    
    @Override
    public void delete(int id) {
        academicClasses.remove(id);
    }
    
    @Override
    public List<AcademicClass> findAll() {
        return new ArrayList<>(academicClasses.values());
    }
}