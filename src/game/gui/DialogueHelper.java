package game.gui;

import javax.swing.JOptionPane;

import game.characters.PartyMember;
import game.core.Interactable;
import game.quests.QuestManager;

public class DialogueHelper {

    public static boolean handleInteraction(Interactable inter, PartyMember[] party, QuestManager quests) {
        int choice = JOptionPane.showConfirmDialog(GameWindow.getInstance(), inter.getInteractionPrompt(),
                "Do you want to interact?", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (choice == JOptionPane.YES_OPTION) {
            return inter.interact(party, quests);
        } else {
            return false;
        }
    }

    public static PartyMember choosePartyMember(PartyMember[] party, String reason) {
        return (PartyMember)JOptionPane.showInputDialog(GameWindow.getInstance(), reason, 
            "Choose a party member", JOptionPane.QUESTION_MESSAGE, null, 
            party, party[0]);
    }

    public static void showErrorMessage(String details, String title) {
        JOptionPane.showMessageDialog(GameWindow.getInstance(), details, title, JOptionPane.ERROR_MESSAGE);
    }

}
