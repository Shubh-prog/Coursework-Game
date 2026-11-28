package game.gui;

import java.awt.BorderLayout;

import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.TitledBorder;

import game.quests.Quest;
import game.quests.QuestManager;

public class QuestPanel extends JPanel {

    private QuestListModel questListModel;

    public QuestPanel(QuestManager quests) {
        questListModel = new QuestListModel(quests);
        JList<Quest> questList = new JList<>(questListModel);

        JScrollPane questScroll = new JScrollPane(questList);
        questScroll.setBorder(new TitledBorder("Quests"));

        setLayout(new BorderLayout());
        add(questScroll, BorderLayout.CENTER);
    }

    public void refresh() {
        questListModel.refresh();
    }

}
