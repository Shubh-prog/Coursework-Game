package game.gui;

import java.awt.BorderLayout;

import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.ListSelectionModel;
import javax.swing.border.TitledBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import game.characters.PartyMember;

public class PartyPanel extends JPanel implements ListSelectionListener {

    private PartyListModel partyListModel;
    private PartyMemberPanel pmPanel;
    private JList<PartyMember> partyList;

    public PartyPanel(PartyMember[] party, PartyMemberPanel pmPanel) {
        partyListModel = new PartyListModel(party);
        partyList = new JList<>(partyListModel);
        partyList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        this.pmPanel = pmPanel;

        partyList.addListSelectionListener(this);

        setBorder(new TitledBorder("Party"));
        setLayout(new BorderLayout());
        add(partyList, BorderLayout.CENTER);
    }

    public void refresh() {
        partyListModel.refresh();
        pmPanel.refresh();
    }

    @Override
    public void valueChanged(ListSelectionEvent e) {
        PartyMember selected = partyList.getSelectedValue();
        pmPanel.setPartyMember(selected);
    }

}
