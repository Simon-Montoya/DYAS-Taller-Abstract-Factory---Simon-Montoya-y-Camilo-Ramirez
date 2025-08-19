package com.balitechy.spacewar.main;


public interface  GameElementFactory {

    Player createPlayer(double x, double y, Game game);
    Bullet createBullet(double x, double y, Game game);
    BackgroundRenderer createBackground();

    

    
}
