package DAO;

import Model.Group;
import java.util.*;

public class GroupDAO implements IDAO<Group> {
    private Map<Integer, Group> groups = new HashMap<>();
    private int currentId = 1;
    
    @Override
    public void create(Group group) {
        group.setId(currentId++);
        groups.put(group.getId(), group);
    }
    
    @Override
    public Group read(int id) {
        return groups.get(id);
    }
    
    @Override
    public void update(Group group) {
        if (groups.containsKey(group.getId())) {
            groups.put(group.getId(), group);
        }
    }
    
    @Override
    public void delete(int id) {
        groups.remove(id);
    }
    
    @Override
    public List<Group> findAll() {
        return new ArrayList<>(groups.values());
    }
    
    public Group findByLabel(String label) {
        for (Group group : groups.values()) {
            if (group.getLabel().equals(label)) {
                return group;
            }
        }
        return null;
    }
}
