package game.characters;

import java.awt.Color;

public class Orc extends Enemy {

    public Orc(String name, int hp) {
        super(name, hp);
    }

    @Override
    public void attack(GameEntity other) {
        System.out.println(this.name + " the Orc smashed " + other.getName() + " with a crushing club!");
        other.takeDamage(3);
    }

    @Override
    public String getMapSymbol() {
        return "O";
    }

    @Override
    public Color getColor() {
        return new Color(178, 34, 34); // Firebrick Red
    }

    @Override
    public String toString() {
        return "ORC: " + name + " [" + curHP + "hp]";
    }

    @Override
    public String getToolTipText() {
        return toString() + " - Brutal berserker (Deals 3 damage)";
    }
}
