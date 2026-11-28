package game.gui;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import game.core.Direction;
import game.core.GameWorld;

public class MovementAdapter extends KeyAdapter {

    private GameWorld gameWorld;

    public MovementAdapter(GameWorld gameWorld) {
        this.gameWorld = gameWorld;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP:
            case 'W':
                moveParty(Direction.NORTH);
                break;

            case KeyEvent.VK_RIGHT:
            case 'D':
                moveParty(Direction.EAST);
                break;

            case KeyEvent.VK_DOWN:
            case 'S':
                moveParty(Direction.SOUTH);
                break;

            case KeyEvent.VK_LEFT:
            case 'A':
                moveParty(Direction.WEST);
                break;

            case KeyEvent.VK_SPACE:
                GameWindow.getInstance().registerDodge();
                break;
        }
    }

    public void moveParty(Direction direction) {
        int partyX = gameWorld.getPartyX();
        int partyY = gameWorld.getPartyY();

        int newX = partyX, newY = partyY;
        switch (direction) {
            case NORTH -> newY = Math.min(partyY + 1, GameWorld.GRID_SIZE - 1);
            case EAST  -> newX = Math.min(partyX + 1, GameWorld.GRID_SIZE - 1);
            case SOUTH -> newY = Math.max(partyY - 1, 0);
            case WEST  -> newX = Math.max(partyX - 1, 0);
        }
        if (newX != partyX || newY != partyY) {
            gameWorld.updatePartyLocation(newX, newY);
            GameWindow.getInstance().refresh();
        }
    }

}
