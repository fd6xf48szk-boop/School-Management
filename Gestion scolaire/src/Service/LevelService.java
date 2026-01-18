package Service;

import Model.Level;
import DAO.LevelDAO;
import java.util.List;

public class LevelService {
    private LevelDAO levelDAO;
    
    public LevelService() {
        this.levelDAO = new LevelDAO();
    }
    
    public void addLevel(Level  level) {
        levelDAO.create(level);
    }
    
    public Level getLevel(int id) {
        return levelDAO.read(id);
    }
    
    public void updateLevel(Level level) {
        levelDAO.update(level);
    }
    
    public void deleteLevel(int id) {
        levelDAO.delete(id);
    }
    
    public List<Level> getAllLevels() {
        return levelDAO.findAll();
    }
    
    public Level findLevelByLabel(String label) {
        return levelDAO.findByLabel(label);
    }
}