package game.characters;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

import game.gui.DialogueHelper;
import game.items.Item;
import game.items.ItemType;
import game.quests.QuestManager;
import game.quests.QuestType;

public abstract class PartyMember extends GameEntity {

    protected int level;
    protected Stats stats;
    protected List<Item> heldItems;

    public PartyMember(String name) {
        super(name);
        this.level = 1;
        this.heldItems = new ArrayList<>();
        this.stats = new Stats();
        this.curHP = stats.getMaxHP();
    }

    public void levelUp() {
        if (!isFainted()) {
            System.out.println(name + " levelled up");
            level++;
            stats.scaleStats(1.25);
        }
    }

    public void heal() {
        this.curHP = stats.getMaxHP();
    }

    public Stats getStats() {
        return this.stats;
    }

    public String toString() {
        return name + " LV" + level;
    }

    public void addHeldItem (Item item) {
        this.heldItems.add(item);
    }

    protected boolean hasItemOfType(ItemType type) {
        for (Item item : heldItems) {
            if (item.getItemType() == type) {
                return true;
            }
        }
        return false;
    }

    public List<Item> getHeldItems() {
        return this.heldItems;
    }

    @Override
    public abstract void attack(GameEntity other);

    @Override
    public boolean interact(PartyMember[] party, QuestManager quests) {
        for (int i = 0; i < party.length; i++) {
            if (party[i] == null) {
                quests.updateProgress(QuestType.RECRUIT);
                party[i] = this;
                return true;
            }
        }

        DialogueHelper.showErrorMessage("No room in party", "No room in party");
        return false;
    }

    @Override
    public String getMapSymbol() {
        return "P";
    }

    @Override
    public String getInteractionPrompt() {
        return "You encounter " + toString() + ". Recruit them?";
    }

    @Override
    public int getRenderSize() {
        return 40;
    }

    @Override
    public String getToolTipText() {
        return toString();
    }

    @Override
    public Color getColor() {
        return Color.BLUE;
    }

}
