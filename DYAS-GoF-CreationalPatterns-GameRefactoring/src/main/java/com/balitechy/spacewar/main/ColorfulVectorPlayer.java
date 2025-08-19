package com.balitechy.spacewar.main;

import java.awt.Color;
import java.awt.Graphics;

public class ColorfulVectorPlayer extends Player {
    public ColorfulVectorPlayer(double x, double y, Game game) {
        super(x, y, game);
    }
    
    @Override
    public void render(Graphics g) {
        g.setColor(Color.BLUE);
        // Draw ship with different colors
        int[] xPoints = {(int)x, (int)x+WIDTH/2, (int)x+WIDTH};
        int[] yPoints = {(int)y+HEIGHT, (int)y, (int)y+HEIGHT};
        g.fillPolygon(xPoints, yPoints, 3);
        g.setColor(Color.RED);
        g.drawPolygon(xPoints, yPoints, 3);
    }
}
