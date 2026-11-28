package game.characters;

import game.gui.WorldObject;

public abstract class GameEntity implements WorldObject {
    protected String name;
    protected int curHP;

    public GameEntity(String name) {
        this.name = name;
    }

    public boolean isFainted() {
        return curHP == 0;
    }

    public String getName() {
        return this.name;
    }

    public void takeDamage (int damage) {
        if (!isFainted()) {
            System.out.println(name + " takes damage: " + damage);
            curHP -= damage;
            if (curHP < 0) curHP = 0;
        }
    }

    public int getCurHP() {
        return this.curHP;
    }

    public void attack (GameEntity other) {
        System.out.println(this.name + " weakly attacked " + other.name);
        other.takeDamage(1);
    }

}
