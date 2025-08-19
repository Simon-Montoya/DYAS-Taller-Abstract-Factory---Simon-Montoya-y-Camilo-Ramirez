package com.balitechy.spacewar.main;

public class SpriteFactory implements GameElementFactory {
    @Override
    public Player createPlayer(double x, double y, Game game) {
        return new SpritePlayer(x, y, game);
    }
    
    @Override
    public Bullet createBullet(double x, double y, Game game) {
    return new SpriteBullet(x, y, game);
    }
    
    @Override
    public BackgroundRenderer createBackground() {
        return new SpriteBackgroundRenderer();
    }
}