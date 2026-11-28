package game.characters;

import java.awt.Color;

import game.gui.DialogueHelper;
import game.gui.GameWindow;
import game.quests.QuestManager;

public class Enemy extends GameEntity {

    public Enemy(String name, int hp) {
        super(name);
        this.curHP = hp;
    }
    
    @Override 
    public String toString() {
        return "ENEMY: " + name + " [" + curHP + "hp]";
    }

    @Override
    public boolean interact(PartyMember[] party, QuestManager questManager) {
        PartyMember leadFighter = DialogueHelper.choosePartyMember(party, "Fighting");
        if (leadFighter != null) {
            GameWindow.getInstance().startCombat(leadFighter, this, questManager);
        }
        // Still need to return something but this isn't relevant any more
        return false;
    }

    @Override 
    public String getInteractionPrompt() {
        return "You encounter the enemy '" + this.name + "'. Do you want to fight?";
    }

    @Override
    public String getMapSymbol() {
        return "E";
    }

    @Override
    public int getRenderSize() {
        return 30;
    }

    @Override
    public String getToolTipText() {
        return toString();
    }

    @Override
    public Color getColor() {
        return Color.GREEN;
    }
}
