package com.balitechy.spacewar.main;

import java.awt.Canvas;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class SpriteBackgroundRenderer extends BackgroundRenderer {
    private BufferedImage background;
    
    @Override
    public void render(Graphics g, Canvas c) throws IOException {
        if (background == null) {
            // Load background image only once
            SpritesImageLoader bg = new SpritesImageLoader("/bg.png");
            bg.loadImage();
            background = bg.getImage(0, 0, 640, 480);
        }
        
        // Draw the background image scaled to canvas size
        g.drawImage(background, 0, 0, c.getWidth(), c.getHeight(), c);
    }
}
