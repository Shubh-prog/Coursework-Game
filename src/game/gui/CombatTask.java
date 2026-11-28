package game.gui;

import game.characters.Enemy;
import game.characters.PartyMember;
import game.quests.QuestManager;
import game.quests.QuestType;

public class CombatTask implements Runnable {

    private PartyMember partyMember;
    private Enemy enemy;
    private QuestManager questManager;
    private GameWindow gameWindow;

    public CombatTask(PartyMember partyMember, Enemy enemy, QuestManager questManager, GameWindow gameWindow) {
        this.partyMember = partyMember;
        this.enemy = enemy;
        this.questManager = questManager;
        this.gameWindow = gameWindow;
    }

    @Override
    public void run() {
        if (partyMember.isFainted() || enemy.isFainted()) {
            return;
        }

        // Party member attacks first
        partyMember.attack(enemy);
        gameWindow.refresh();

        if (!partyMember.isFainted() && !enemy.isFainted()) {
            System.out.println(enemy.getName() + " prepares to counterattack! Press SPACE to dodge!");
            gameWindow.enableDodge(true);
            try {
                Thread.sleep(4000);
            } catch (InterruptedException e) {
                System.out.println("Dodge reaction triggered!");
            }
            boolean dodged = gameWindow.hasDodged();
            gameWindow.enableDodge(false);

            if (dodged) {
                System.out.println(partyMember.getName() + " successfully dodged! " + enemy.getName() + " takes 2 recoil damage.");
                gameWindow.showDodgeSuccess();
                enemy.takeDamage(2);
            } else {
                System.out.println(partyMember.getName() + " failed to dodge! " + enemy.getName() + " counterattacks.");
                gameWindow.showDodgeFailure();
                enemy.attack(partyMember);
            }

            try {
                Thread.sleep(800);
            } catch (InterruptedException e) {
                // Handled
            }
            gameWindow.clearDodgeLabel();
        }

        gameWindow.refresh();

        if (enemy.isFainted()) {
            System.out.println("Enemy has been defeated!");
            gameWindow.getGameWorld().removeWorldObject(enemy);
            questManager.updateProgress(QuestType.DEFEAT);
        }

        gameWindow.refresh();
        gameWindow.getGameWorld().checkEndGame();
    }

}
