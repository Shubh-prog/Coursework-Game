package game.gui;

import java.util.Arrays;

import javax.swing.AbstractListModel;

import game.characters.PartyMember;

public class PartyListModel extends AbstractListModel<PartyMember> {

    private PartyMember[] party;

    public PartyListModel(PartyMember[] party) {
        this.party = party;
    }

    @Override
    public PartyMember getElementAt(int index) {
        return party[index];
    }

    @Override
    public int getSize() {
        return (int)Arrays.stream(party).filter(p -> p != null).count();
    }

    public void refresh() {
        fireContentsChanged(this, 0, getSize());
    }

}
