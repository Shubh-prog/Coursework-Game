package game.characters;

import game.items.Item;
import game.items.ItemType;

public class Warrior extends PartyMember {

    public Warrior(String name) {
        super(name);
    }

    @Override 
    public void attack (GameEntity other) {
        int numStrengthItems = 0;
        for (Item item : heldItems) {
            if (item.getItemType() == ItemType.STRENGTH) {
                numStrengthItems++;
            }
        }
        if (numStrengthItems > 0) {
            System.out.println(this.name + " attacked " + other.name + " with a mighty sword!");
            other.takeDamage(this.stats.getStrength() * (numStrengthItems + 1));
        } else {
            System.out.println(this.name + " attacked " + other.name);
            other.takeDamage(this.stats.getStrength());
        }

    }

    @Override 
    public String toString() {
        return "WARRIOR: " + super.toString();
    }

}
