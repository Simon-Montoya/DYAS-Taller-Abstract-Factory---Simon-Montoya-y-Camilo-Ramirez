package com.balitechy.spacewar.main;

public class ColorfulVectorFactory implements GameElementFactory {
    @Override
    public Player createPlayer(double x, double y, Game game) {
        return new ColorfulVectorPlayer(x, y, game);
    }
    
    @Override
    public Bullet createBullet(double x, double y, Game game) {
        return new ColorfulVectorBullet(x, y);
    }
    
    @Override
    public BackgroundRenderer createBackground() {
        return new ColorfulVectorBackgroundRenderer();
    }
}
