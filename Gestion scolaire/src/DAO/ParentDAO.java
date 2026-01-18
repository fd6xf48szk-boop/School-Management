package DAO;

import java.util.*;
import Model.Parent;

public class ParentDAO implements IDAO<Parent> {
    private Map<Integer, Parent> parents = new HashMap<>();
    private int currentId = 1;
    
    @Override
    public void create(Parent parent) {
        parent.setId(currentId++);
        parents.put(parent.getId(), parent);
    }
    
    @Override
    public Parent read(int id) {
        return parents.get(id);
    }
    
    @Override
    public void update(Parent parent) {
        if (parents.containsKey(parent.getId())) {
            parents.put(parent.getId(), parent);
        }
    }
    
    @Override
    public void delete(int id) {
        parents.remove(id);
    }
    
    @Override
    public List<Parent> findAll() {
        return new ArrayList<>(parents.values());
    }
    
    public Parent findByCin(String cin) {
        return parents.values().stream()
            .filter(p -> p.getCin().equals(cin))
            .findFirst()
            .orElse(null);
    }
}