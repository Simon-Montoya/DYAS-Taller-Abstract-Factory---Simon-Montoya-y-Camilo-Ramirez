package com.balitechy.spacewar.main;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Graphics;

public class VectorBackgroundRenderer extends BackgroundRenderer {
    @Override
    public void render(Graphics g, Canvas c) {
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, c.getWidth(), c.getHeight());
        
        // Draw star field
        g.setColor(Color.WHITE);
        for(int i=0; i<100; i++) {
            int x = (int)(Math.random() * c.getWidth());
            int y = (int)(Math.random() * c.getHeight());
            g.drawLine(x, y, x, y);
        }
    }
}
