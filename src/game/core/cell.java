package game.core;

import java.util.ArrayList;
import java.util.List;

import game.gui.WorldObject;

public class Cell {
    private List<WorldObject> worldObjects;

    public Cell() {
        this.worldObjects = new ArrayList<>();
    }

    public void addWorldObject (WorldObject worldObject) {
        worldObjects.add(worldObject);
    }

    public void removeWorldObject (WorldObject worldObject) {
        worldObjects.remove(worldObject);
    }

    public List<WorldObject> getWorldObjects() {
        return this.worldObjects;
    }

    @Override
    public String toString() {
        List<String> strings = new ArrayList<>();
        for (WorldObject worldObject : worldObjects) {
            strings.add(worldObject.getMapSymbol());
        }
        return strings.toString();
    }

}
