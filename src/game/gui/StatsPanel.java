package game.gui;

import java.awt.GridLayout;

import javax.swing.JLabel;
import javax.swing.JPanel;

import game.characters.PartyMember;
import game.characters.Stats;

public class StatsPanel extends JPanel {

    private JLabel strLabel;
    private JLabel intLabel;
    private JLabel dexLabel;
    private JLabel chaLabel;
    private JLabel maxHPLabel;
    private PartyMember partyMember;

    public StatsPanel() {
        setLayout(new GridLayout(0, 2));
        add(new JLabel("Strength"));
        strLabel = new JLabel("");
        add(strLabel);
        add(new JLabel("Intelligence"));
        intLabel = new JLabel("");
        add(intLabel);
        add(new JLabel("Dexterity"));
        dexLabel = new JLabel("");
        add(dexLabel);
        add(new JLabel("Charisma"));
        chaLabel = new JLabel("");
        add(chaLabel);
        add(new JLabel("Max HP"));
        maxHPLabel = new JLabel("");
        add(maxHPLabel);

        partyMember = null;
    }

    public void setPartyMember(PartyMember partyMember) {
        this.partyMember = partyMember;
        refresh();
    }

    public void refresh() {
        if (partyMember != null) {
            Stats stats = partyMember.getStats();
            strLabel.setText(String.valueOf(stats.getStrength()));
            intLabel.setText(String.valueOf(stats.getIntelligence()));
            dexLabel.setText(String.valueOf(stats.getDexterity()));
            chaLabel.setText(String.valueOf(stats.getCharisma()));
            maxHPLabel.setText(String.valueOf(stats.getMaxHP()));
        } else {
            strLabel.setText("");
            intLabel.setText("");
            dexLabel.setText("");
            chaLabel.setText("");
            maxHPLabel.setText("");
        }
    }

}
