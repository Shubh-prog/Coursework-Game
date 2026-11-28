package game.characters;

import java.awt.Color;

public class BossDragon extends Enemy {

    public BossDragon(String name, int hp) {
        super(name, hp);
    }

    @Override
    public void attack(GameEntity other) {
        System.out.println(this.name + " the Ancient Dragon unleashed a torrent of scorching fire on " + other.getName() + "!");
        other.takeDamage(4);
    }

    @Override
    public String getMapSymbol() {
        return "B";
    }

    @Override
    public int getRenderSize() {
        return 36; // Larger visual size for boss
    }

    @Override
    public Color getColor() {
        return new Color(138, 43, 226); // Blue Violet
    }

    @Override
    public String toString() {
        return "DRAGON BOSS: " + name + " [" + curHP + "hp]";
    }

    @Override
    public String getToolTipText() {
        return toString() + " - Elite boss monster (Deals 4 damage fire breath!)";
    }
}
