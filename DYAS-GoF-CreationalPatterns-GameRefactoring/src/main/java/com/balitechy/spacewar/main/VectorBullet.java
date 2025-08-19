package com.balitechy.spacewar.main;

import java.awt.Color;
import java.awt.Graphics;

public class VectorBullet extends Bullet {
    public VectorBullet(double x, double y) {
        super(x, y);
    }

    @Override
    public void tick() {
        y -= 5;
    }

    @Override
    public void render(Graphics g) {
        g.setColor(Color.WHITE);
        g.drawLine((int)x, (int)y, (int)x, (int)y-HEIGHT);
    }

    @Override
    public double getY() {
        return y;
    }
}