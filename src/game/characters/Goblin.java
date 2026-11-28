package game.characters;

import java.awt.Color;

public class Goblin extends Enemy {

    public Goblin(String name, int hp) {
        super(name, hp);
    }

    @Override
    public void attack(GameEntity other) {
        System.out.println(this.name + " the Goblin lunged swiftly at " + other.getName() + " with a poisoned dagger!");
        other.takeDamage(2);
    }

    @Override
    public String getMapSymbol() {
        return "G";
    }

    @Override
    public Color getColor() {
        return new Color(46, 139, 87); // Sea Green
    }

    @Override
    public String toString() {
        return "GOBLIN: " + name + " [" + curHP + "hp]";
    }

    @Override
    public String getToolTipText() {
        return toString() + " - Agile skirmisher (Deals 2 damage)";
    }
}
