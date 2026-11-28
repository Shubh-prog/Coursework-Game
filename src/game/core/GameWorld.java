package game.core;

import java.util.Iterator;
import java.util.List;
import java.util.Random;

import game.characters.BossDragon;
import game.characters.Enemy;
import game.characters.Goblin;
import game.characters.Mage;
import game.characters.Orc;
import game.characters.Paladin;
import game.characters.PartyMember;
import game.characters.Rogue;
import game.characters.Warrior;
import game.gui.DialogueHelper;
import game.gui.GameWindow;
import game.gui.WorldObject;
import game.items.Item;
import game.items.ItemType;
import game.quests.Quest;
import game.quests.QuestManager;
import game.quests.QuestType;

public class GameWorld {

    private Cell[][] cells;
    private PartyMember[] party;
    private int partyX, partyY;
    private QuestManager questManager;

    // Constants
    public static final int GRID_SIZE = 5;
    private static final int MAX_QUESTS = 3;
    private static final int PARTY_SIZE = 5;

    public static final Random RAND = new Random();

    public GameWorld (PartyMember hero) {
        cells = new Cell[GRID_SIZE][];
        for (int i = 0; i < GRID_SIZE; i++) {
            cells[i] = new Cell[GRID_SIZE];
            for (int j = 0; j < GRID_SIZE; j++) {
                Cell cell = new Cell();
                if (!(i == GRID_SIZE-1 && j == GRID_SIZE-1)) {
                    Double d = RAND.nextDouble();
                    if (d < 0.1) {
                        cell.addWorldObject (createRandomPartyMember());
                    } else if (d < 0.2) {
                        cell.addWorldObject (createRandomEnemy());
                    } else if (d < 0.3) {
                        cell.addWorldObject (createRandomItem());
                    }
                }
                cells[i][j] = cell;
            }
        }

        party = new PartyMember[PARTY_SIZE];
        party[0] = hero;

        questManager = new QuestManager(party);
        int numTypes = QuestType.values().length;
        while (questManager.getNumQuests() < MAX_QUESTS) {
            QuestType type = QuestType.values()[RAND.nextInt(numTypes)];
            int target = RAND.nextInt(1, 5);
            questManager.addQuest(new Quest(type, target));
        }

        partyX = GRID_SIZE - 1;
        partyY = GRID_SIZE - 1;
        updatePartyLocation(partyX, partyY);
    }

    public Cell[][] getCells() {
        return this.cells;
    }

    public QuestManager getQuests() {
        return questManager;
    }

    private Item createRandomItem() {
        ItemType[] types = ItemType.values();
        ItemType type = types[RAND.nextInt(types.length)];
        return new Item(generateRandomString(), type);
    }

    // https://www.baeldung.com/java-random-string#bd-java8-alphabetic
    private String generateRandomString() {
        int leftLimit = 97; // letter 'a'
        int rightLimit = 122; // letter 'z'
        int targetStringLength = 6;

        String generatedString = RAND.ints(leftLimit, rightLimit + 1)
            .limit(targetStringLength)
            .collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append)
            .toString();

        return generatedString;
    }

    private Enemy createRandomEnemy() {
        int roll = RAND.nextInt(100);
        if (roll < 45) {
            return new Goblin(generateRandomString(), RAND.nextInt(6, 11));
        } else if (roll < 85) {
            return new Orc(generateRandomString(), RAND.nextInt(12, 19));
        } else {
            return new BossDragon(generateRandomString(), RAND.nextInt(20, 31));
        }
    }

    private PartyMember createRandomPartyMember() {
        switch (RAND.nextInt(4)) {
            case 0:
                return new Warrior(generateRandomString());

            case 1:
                return new Mage(generateRandomString());

            case 2:
                return new Paladin(generateRandomString());
            
            default:
                return new Rogue(generateRandomString());
        }
    }

    public void updatePartyLocation(int newX, int newY) {
        if (newX != partyX || newY != partyY) {
            partyX = newX;
            partyY = newY;
            Iterator<WorldObject> iter = cells[partyX][partyY].getWorldObjects().iterator();
    
            while (iter.hasNext()) {
                WorldObject worldObject = iter.next();
                if (DialogueHelper.handleInteraction(worldObject, party, questManager)) {
                    iter.remove();
                }
            }

            GameWindow.getInstance().refresh();
            checkEndGame();
        }
    }

    public void removeWorldObject (WorldObject obj) {
        List<WorldObject> objects = cells[partyX][partyY].getWorldObjects();
        objects.remove(obj);
    }

    public void checkEndGame() {
        if (questManager.getNumQuests() == 0) {
            GameWindow.getInstance().gameOver(true);
        } else {
            // Check if party is fainted
            boolean allFainted = true;
            for (PartyMember pm : party) {
                if (pm != null && !pm.isFainted()) {
                    allFainted = false;
                    break;
                }
            }
            if (allFainted) {
                GameWindow.getInstance().gameOver(false);
            }
        }
    }


    public PartyMember[] getParty() {
        return this.party;
    }

    public Cell getCell(int i, int j) {
        return cells[i][j];
    }

    public int getPartyX() {
        return partyX;
    }

    public int getPartyY() {
        return partyY;
    }
}
