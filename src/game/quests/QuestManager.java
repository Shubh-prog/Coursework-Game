package game.quests;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import game.characters.PartyMember;

public class QuestManager {

    private Set<Quest> completedQuests;
    private Map<Quest, Integer> questProgress;

    private PartyMember[] party;

    public QuestManager(PartyMember[] party) {
        this.party = party;
        completedQuests = new HashSet<>();
        questProgress = new HashMap<>();
    }

    public boolean addQuest (Quest quest) {
        if (questProgress.containsKey(quest)) {
            return false;
        } 
        questProgress.put(quest, 0);
        return true;
    }

    public int getNumQuests() {
        return getQuests().size();
    }

    public List<Quest> getQuests() {
        List<Quest> result = new ArrayList<>();
        for (Quest quest : questProgress.keySet()) {
            if (!completedQuests.contains(quest)) {
                result.add(quest);
            }
        }
        Collections.sort(result);
        return result;
    }

    public void updateProgress (QuestType type) {
        for (Quest quest : questProgress.keySet()) {
            if (quest.getType() == type && !completedQuests.contains(quest)) {
                int value = questProgress.get(quest);
                value++;
                questProgress.put(quest, value);
                quest.setProgress(value);
                if (value >= quest.getTarget()) {
                    System.out.println("Quest completed: " + quest);
                    completedQuests.add(quest);
                    for (PartyMember pm : party) {
                        if (pm != null) {
                            pm.levelUp();
                        }
                    }
                }
            }
        }
    }
}
