package com.balitechy.spacewar.main;

public class VectorFactory implements GameElementFactory {
    @Override
    public Player createPlayer(double x, double y, Game game) {
        return new VectorPlayer(x, y, game);
    }
    
    @Override
    public Bullet createBullet(double x, double y, Game game) {
        return new VectorBullet(x, y);
    }
    
    @Override
    public BackgroundRenderer createBackground() {
        return new VectorBackgroundRenderer();
    }
}
