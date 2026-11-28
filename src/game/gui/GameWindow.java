package game.gui;

import java.awt.Color;
import java.awt.Font;

import java.io.PrintStream;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.WindowConstants;

import game.characters.Enemy;
import game.characters.Mage;
import game.characters.Paladin;
import game.characters.PartyMember;
import game.characters.Rogue;
import game.characters.Warrior;
import game.core.GameWorld;
import game.quests.QuestManager;

public class GameWindow extends JFrame {
	private static final GameWindow _INSTANCE = new GameWindow();
	private GameWorld gameWorld;
	private GameWorldPanel gameWorldPanel;
	private PartyPanel partyPanel;
	private QuestPanel questPanel;

	private JLabel dodgeLabel;

	public static GameWindow getInstance() {
		return _INSTANCE;
	}

	private GameWindow() {
		super("Adventure Game");
		setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		setLocationByPlatform(true);
		setResizable(false);
		
		try {
			UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
		} catch (ClassNotFoundException | InstantiationException
				| IllegalAccessException | UnsupportedLookAndFeelException e) {
			// Don't care, it'll just not look like a native application
		}

		String name = (String)JOptionPane.showInputDialog(this, "Name the hero", "What is your name?", 
			JOptionPane.QUESTION_MESSAGE, null, null, "Rowan");
		if (name == null) {
			System.exit(0);
		}

		String[] classes = { "Warrior", "Mage", "Rogue", "Paladin" };
		int start = GameWorld.RAND.nextInt(classes.length);
		String selectedClass = (String)JOptionPane.showInputDialog(this, "Choose a starting class", "Character creation", 
			JOptionPane.QUESTION_MESSAGE, null, classes, classes[start]);
		if (selectedClass == null) {
			System.exit(0);
		}
		PartyMember hero = null;
		switch (selectedClass) {
			case "Warrior":
				hero = new Warrior(name);
				break;

			case "Mage":
				hero = new Mage(name);
				break;
			
			case "Rogue":
				hero = new Rogue(name);
				break;

			case "Paladin":
				hero = new Paladin(name);
				break;
		}
		if (hero == null) {
			// Can't happen but let's be safe
			System.exit(0);
		}
		
		gameWorld = new GameWorld(hero);

		gameWorldPanel = new GameWorldPanel(gameWorld);
		
		JTextArea logArea = new JTextArea(10, 80);
		logArea.setEditable(false);
		logArea.setLineWrap(true);
		logArea.setWrapStyleWord(true);
		JScrollPane logScroll = new JScrollPane(logArea);

		System.setOut(new PrintStream(new JTextAreaOutputStream(logArea)));

		PartyMemberPanel pmp = new PartyMemberPanel();
		partyPanel = new PartyPanel(gameWorld.getParty(), pmp);

		Box rightBox = Box.createVerticalBox();
		rightBox.add(partyPanel);
		rightBox.add(pmp);

        dodgeLabel = new JLabel("    ");
        dodgeLabel.setBackground(Color.WHITE);
        dodgeLabel.setForeground(Color.RED.darker());
        dodgeLabel.setFont(dodgeLabel.getFont().deriveFont(Font.BOLD).deriveFont(24.0f));
        dodgeLabel.setHorizontalTextPosition(SwingConstants.CENTER);

		rightBox.add(dodgeLabel);

		questPanel = new QuestPanel(gameWorld.getQuests());
		rightBox.add(questPanel);

		Box topBox = Box.createHorizontalBox();
		topBox.add(gameWorldPanel);
		topBox.add(rightBox);
		getContentPane().setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));
		getContentPane().add(topBox);
		getContentPane().add(logScroll);

		pack();
	}

	public void refresh() {
        partyPanel.refresh();
        questPanel.refresh();
        gameWorldPanel.repaint();
	}

	public GameWorldPanel getGameWorldPanel() {
		return this.gameWorldPanel;
	}

	public GameWorld getGameWorld() {
		return this.gameWorld;
	}

	private boolean dodge;
	private Thread combatThread;

	public void startCombat (PartyMember partyMember, Enemy enemy, QuestManager questManager) {
		this.dodge = false;
		CombatTask combatTask = new CombatTask(partyMember, enemy, questManager, this);
		combatThread = new Thread(combatTask);
		combatThread.start();
    }

    public void enableDodge(boolean dodging) {
		if (dodging) {
			this.dodge = false;
		}
		dodgeLabel.setForeground(Color.RED.darker());
        dodgeLabel.setText(dodging ? "DODGE NOW" : "   ");
        refresh();
    }

	public void registerDodge() {
		System.out.println("Dodge attempted");
		this.dodge = true;
		
		if (combatThread != null && combatThread.isAlive()) {
			combatThread.interrupt();
		}
	}

	public void showDodgeSuccess() {
		dodgeLabel.setForeground(new Color(0, 153, 51));
		dodgeLabel.setText("DODGED!");
		refresh();
	}

	public void showDodgeFailure() {
		dodgeLabel.setForeground(Color.RED.darker());
		dodgeLabel.setText("HIT TAKEN!");
		refresh();
	}

	public void clearDodgeLabel() {
		dodgeLabel.setText("   ");
		refresh();
	}

	public boolean hasDodged() {
		return this.dodge;
	}

    public void gameOver(boolean win) {
		if (win) {
			JOptionPane.showMessageDialog(this, "You won.", "Game over", JOptionPane.INFORMATION_MESSAGE);
		} else {
			JOptionPane.showMessageDialog(this, "YOU DIED.", "Game over", JOptionPane.ERROR_MESSAGE);
		}
		System.exit(0);
    }

	
	public static void main(String[] args) {
		SwingUtilities.invokeLater(new Runnable() {
			@Override
			public void run() {
				_INSTANCE.setVisible(true);
			}
		});
	}


}
