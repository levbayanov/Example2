package com.example.example2;

import android.graphics.Canvas;

public abstract class Unit {
    protected int x;
    protected int y;
    public abstract void draw(Canvas canvas);
    public abstract void move();

    public void setXY(int x, int y){
        this.x = x;
        this.y = y;
    }

    public int getX(){
        return x;
    }

    public int getY(){
        return y;
    }

    public abstract int getCenterX();

    public abstract int getCenterY();
    public abstract int getRadius();
    public abstract boolean intersect(Unit unit);

}
