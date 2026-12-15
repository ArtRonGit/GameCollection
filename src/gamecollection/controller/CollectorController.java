package gamecollection.controller;

import gamecollection.Collector;
import gamecollection.GameModelManager;
import java.io.IOException;

public class CollectorController {
    private final GameModelManager manager;
    private Collector currentCollector;

    public CollectorController(GameModelManager manager, Collector currentCollector) {
        this.manager = manager;
        this.currentCollector = currentCollector;
    }

    // ADD COLLECTOR

    public boolean addCollector(int id, String username) {
        if (id <= 0 || username == null || username.isBlank()) {
            return false;
        }

        // CHECK FOR DUPLICATE ID

        for (int i = 0; i < manager.getNumberOfCollectors(); i++) {
            if (manager.getCollector(i).getId() == id) {
                return false;
            }
        }

        Collector collector = new Collector(id, username.trim());

        manager.addCollector(collector);

        return true;
    }

    // SELECT COLLECTOR BY INDEX

    public void selectCollector(int index) {
        Collector collector = manager.getCollector(index);

        if (collector != null) {
            currentCollector = collector;
        }
    }

    // GET CURRENT COLLECTOR

    public Collector getCurrentCollector() {
        return currentCollector;
    }

    // GET COLLECTOR BY INDEX

    public Collector getCollector(int index) {
        return manager.getCollector(index);
    }

    // GET NUMBER OF COLLECTORS

    public int getNumberOfCollectors() {
        return manager.getNumberOfCollectors();
    }

    // CHANGE USERNAME

    public boolean changeUsername(String username) {
        if (currentCollector == null || username == null || username.isBlank()) {
            return false;
        }

        currentCollector.setUsername(username.trim());

        return true;
    }

    // SAVE ALL COLLECTORS

    public void save() throws IOException {
        manager.save();
    }
}