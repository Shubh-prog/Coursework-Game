package game.characters;

import game.items.ItemType;

public class Rogue extends PartyMember {

    public Rogue(String name) {
        super(name);
    }

    @Override 
    public void attack (GameEntity other) {
        System.out.println(this.name + " sneak-attacked " + other.name);
        other.takeDamage(this.stats.getDexterity());
    }

    @Override
    public void takeDamage(int damage) {
        if (hasItemOfType(ItemType.STEALTH)) {
            System.out.println(this.name + " dodged the attack!");
            // No damage
        } else {
            super.takeDamage(damage);
        }
    }

    @Override 
    public String toString() {
        return "ROGUE: " + super.toString();
    }

}
