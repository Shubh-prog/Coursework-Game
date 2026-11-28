package game.gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JScrollPane;
import javax.swing.border.TitledBorder;

import game.characters.PartyMember;
import game.items.Item;

public class PartyMemberPanel extends JPanel implements ActionListener {

    private PartyMember partyMember;
    private JButton healButton;
    private JProgressBar healthBar;
    private TitledBorder border;
    private StatsPanel statsPanel;
    private DefaultListModel<Item> heldItemModel;
    
    public PartyMemberPanel() {
        border = new TitledBorder("");
        setBorder(border);

        JPanel topPanel = new JPanel();

        // Stats
        statsPanel = new StatsPanel();

        heldItemModel = new DefaultListModel<>();
        JList<Item> heldItemList = new JList<>(heldItemModel);
        JScrollPane heldItemScroll = new JScrollPane(heldItemList);
        heldItemScroll.setBorder(new TitledBorder("Held items"));

        // HP and healing
        healButton = new JButton("Heal");
        healButton.addActionListener(this);

        JPanel healthPanel = new JPanel();
        healthPanel.setLayout(new BoxLayout(healthPanel, BoxLayout.X_AXIS));
        healthPanel.setBorder(new TitledBorder("Hit points"));
        healthBar = new JProgressBar(0, 100);
        healthBar.setStringPainted(false);
        healthPanel.add(healthBar);
        healthPanel.add(healButton);

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        add(Box.createVerticalGlue());
        add(topPanel);
        add(statsPanel);
        add(healthPanel);
        add(heldItemScroll);
        add(Box.createVerticalGlue());
    }

    public void setPartyMember (PartyMember partyMember) {
        this.partyMember = partyMember;
        refresh();
    }

    public void refresh() {
        if (partyMember != null) {
            border.setTitle(partyMember.getName());
            healthBar.setMaximum(partyMember.getStats().getMaxHP());
            healthBar.setValue(partyMember.getCurHP());
            healButton.setEnabled(healthBar.getMaximum() > healthBar.getValue());
            heldItemModel.removeAllElements();
            heldItemModel.addAll(partyMember.getHeldItems());
        } else {
            border.setTitle("");
            healButton.setEnabled(false);
            heldItemModel.removeAllElements();
        }

        statsPanel.setPartyMember(partyMember);
        statsPanel.refresh();
        repaint();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == healButton) {
            partyMember.heal();
            refresh();
        }
    }

}
