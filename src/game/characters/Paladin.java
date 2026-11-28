package game.characters;

import java.awt.Color;

import game.items.Item;
import game.items.ItemType;

public class Paladin extends PartyMember {

    public Paladin(String name) {
        super(name);
    }

    @Override
    public void attack(GameEntity other) {
        int baseDamage = this.stats.getStrength() + (this.stats.getIntelligence() / 2);
        if (baseDamage < 1) {
            baseDamage = 1;
        }

        int bonus = 0;
        for (Item item : heldItems) {
            if (item.getItemType() == ItemType.STRENGTH || item.getItemType() == ItemType.MAGIC) {
                bonus += 2;
            }
        }

        int totalDamage = baseDamage + bonus;
        System.out.println(this.name + " smote " + other.getName() + " with holy radiance dealing " + totalDamage + " damage!");
        other.takeDamage(totalDamage);

        // Paladin's divine grace restores 1 HP to self (capped at maxHP)
        if (this.curHP < this.stats.getMaxHP()) {
            this.curHP++;
            System.out.println(this.name + " is restored by holy grace (+1 HP, now " + this.curHP + "/" + this.stats.getMaxHP() + ").");
        }
    }

    @Override
    public Color getColor() {
        return new Color(30, 144, 255); // Dodger Blue
    }

    @Override
    public String toString() {
        return "PALADIN: " + super.toString();
    }
}
