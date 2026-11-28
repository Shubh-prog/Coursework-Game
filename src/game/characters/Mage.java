package game.characters;

import game.items.ItemType;

public class Mage extends PartyMember {

    public Mage(String name) {
        super(name);
    }

    @Override 
    public void attack (GameEntity other) {
        System.out.println(this.name + " cast a spell on " + other.name);
        int damage = this.stats.getIntelligence();
        other.takeDamage(damage);

        if (hasItemOfType(ItemType.MAGIC)) {
            System.out.println("The held item avoided recoil damage");
        } else {
            System.out.println(this.name + " took recoil damage");
            this.takeDamage(damage/2);
        }
    }


    @Override 
    public String toString() {
        return "MAGE: " + super.toString();
    }
}
