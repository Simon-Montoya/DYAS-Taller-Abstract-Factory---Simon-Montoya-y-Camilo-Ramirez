package com.balitechy.spacewar.main;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;

public class ColorfulVectorBackgroundRenderer extends BackgroundRenderer {
    @Override
    public void render(Graphics g, Canvas c) {
        
        GradientPaint gradient = new GradientPaint(0, 0, Color.DARK_GRAY, 
                                                 c.getWidth(), c.getHeight(), Color.BLACK);
        ((Graphics2D)g).setPaint(gradient);
        g.fillRect(0, 0, c.getWidth(), c.getHeight());
        
        // Colorful stars
        for(int i=0; i<100; i++) {
            int x = (int)(Math.random() * c.getWidth());
            int y = (int)(Math.random() * c.getHeight());
            g.setColor(new Color((int)(Math.random() * 0x1000000)));
            g.fillOval(x, y, 2, 2);
        }
    }
}
