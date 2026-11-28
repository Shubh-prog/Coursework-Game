package game.gui;

import java.awt.Color;
import java.awt.Graphics;

import game.core.GameWorld;

public class Renderer {

    public static void render (Renderable renderable, int gridX, int gridY, Graphics g) {
        int realX = gridX * GameWorldPanel.SQUARE_SIZE;
        int realY = (GameWorld.GRID_SIZE - gridY - 1) * GameWorldPanel.SQUARE_SIZE;
        int size = renderable.getRenderSize();
        int renderX = realX + (GameWorldPanel.SQUARE_SIZE - size)/2;
        int renderY = realY + (GameWorldPanel.SQUARE_SIZE - size)/2;
        g.setColor(renderable.getColor());
        g.fillRect(renderX, renderY, size, size);
        g.setColor(Color.white);
        g.drawRect(renderX, renderY, size, size);
    }

}
