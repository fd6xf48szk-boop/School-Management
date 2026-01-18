package DAO;

import Model.Level;
import java.util.*;

public class LevelDAO implements IDAO<Level> {
    private Map<Integer, Level> levels = new HashMap<>();
    private int currentId = 1;
    
    @Override
    public void create(Level level) {
        level.setId(currentId++);
        levels.put(level.getId(), level);
    }
    
    @Override
    public Level read(int id) {
        return levels.get(id);
    }
    
    @Override
    public void update(Level level) {
        if (levels.containsKey(level.getId())) {
            levels.put(level.getId(), level);
        }
    }
    
    @Override
    public void delete(int id) {
        levels.remove(id);
    }
    
    @Override
    public List<Level> findAll() {
        return new ArrayList<>(levels.values());
    }
    
    public Level findByLabel(String label) {
        for (Level level : levels.values()) {
            if (level.getLabel().equalsIgnoreCase(label)) {
                return level;
            }
        }
        return null;
    }
}