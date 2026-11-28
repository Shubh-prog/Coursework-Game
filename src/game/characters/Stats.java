package game.characters;

import game.core.GameWorld;

public class Stats {
    private int strength;
    private int dexterity;
    private int intelligence;
    private int charisma;
    private int maxHP;

    public Stats() {
        // Updated to have minimum 3 so levelUp is less silly
        this.strength = GameWorld.RAND.nextInt(3, 11);
        this.dexterity = GameWorld.RAND.nextInt(3, 11);
        this.intelligence = GameWorld.RAND.nextInt(3, 11);
        this.charisma = GameWorld.RAND.nextInt(3, 11);

        this.maxHP = GameWorld.RAND.nextInt(3, 11);
    }

    public int getStrength() {
        return strength;
    }

    public int getDexterity() {
        return dexterity;
    }

    public int getIntelligence() {
        return intelligence;
    }

    public int getCharisma() {
        return charisma;
    }

    public int getMaxHP() {
        return maxHP;
    }

    public void scaleStats(double factor) {
        strength *= factor;
        dexterity *= factor;
        intelligence *= factor;
        charisma *= factor;
        maxHP *= factor;
    }

    public String toString() {
        return "STR:" + strength + " DEX:" + dexterity + " INT:" + intelligence
                + " CHR:" + charisma + " maxHP:" + maxHP;
    }

}
