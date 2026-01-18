package Controller;

import Model.Level;
import Service.LevelService;
import java.util.List;

public class LevelController {
    private LevelService levelService;
    
    public LevelController() {
        this.levelService = new LevelService();
    }
    
    public void createLevel(String label) {
        try {
            Level level = new Level(0, label);
            levelService.addLevel(level);
            System.out.println("Niveau créé avec succès!");
        } catch (Exception e) {
            System.out.println("Erreur: " + e.getMessage());
        }
    }
    
    public void displayLevel(int id) {
        Level level = levelService.getLevel(id);
        if (level != null) {
            System.out.println(level);
        } else {
            System.out.println("Niveau introuvable!");
        }
    }
    
    public void displayAllLevels() {
        List<Level> levels = levelService.getAllLevels();
        if (levels.isEmpty()) {
            System.out.println("Aucun niveau trouvé.");
        } else {
            levels.forEach(System.out::println);
        }
    }
    
    public void deleteLevel(int id) {
        try {
            levelService.deleteLevel(id);
            System.out.println("Niveau supprimé avec succès!");
        } catch (Exception e) {
            System.out.println("Erreur: " + e.getMessage());
        }
    }
}
