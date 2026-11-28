package game.core;

import game.characters.PartyMember;
import game.quests.QuestManager;

public interface Interactable {

    String getMapSymbol();
    boolean interact (PartyMember[] party, QuestManager quests);
    String getInteractionPrompt();

}
