package game.items;

import java.awt.Color;

import game.characters.PartyMember;
import game.gui.DialogueHelper;
import game.gui.WorldObject;
import game.quests.QuestManager;
import game.quests.QuestType;

public class Item implements WorldObject {

    private String name;
    private ItemType itemType;

    public Item(String name, ItemType itemType) {
        this.name = name;
        this.itemType = itemType;
    }

    public String getName() {
        return name;
    }

    public ItemType getItemType() {
        return itemType;
    }

    @Override
    public String toString() {
        return name + "(" + itemType + ")";
    }

    @Override
    public String getMapSymbol() {
        return itemType.toString().substring(0, 3);
    }

    @Override
    public boolean interact(PartyMember[] party, QuestManager questManager) {
        PartyMember pm = DialogueHelper.choosePartyMember(party, "Equip the item");
        if (pm != null) {
            pm.addHeldItem(this);
            questManager.updateProgress(QuestType.COLLECT);
            return true;
        } else {
            return false;
        }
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
        return Color.YELLOW;
    }

    @Override
    public String getInteractionPrompt() {
        return "You found an item of type " + this.itemType + ". Collect it?";
    }
    
}
