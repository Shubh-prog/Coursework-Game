package game.gui;

import java.awt.Color;

public class PartyRenderable implements Renderable {

    @Override
    public int getRenderSize() {
        return 25;
    }

    @Override
    public String getToolTipText() {
        return "Party";
    }

    @Override
    public Color getColor() {
        return Color.RED;
    }

}
