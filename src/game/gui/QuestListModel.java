package game.gui;

import javax.swing.AbstractListModel;

import game.quests.Quest;
import game.quests.QuestManager;

public class QuestListModel extends AbstractListModel<Quest> {

    private QuestManager questManager;

    public QuestListModel(QuestManager questManager) {
        this.questManager = questManager;
    }

    @Override
    public Quest getElementAt(int index) {
        return questManager.getQuests().get(index);
    }

    @Override
    public int getSize() {
        return questManager.getNumQuests();
    }

    public void refresh() {
        fireContentsChanged(this, 0, getSize());
    }

}
