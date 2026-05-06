package com.example.example2;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

import java.util.LinkedList;

public class EnemyBird extends Unit{
    private Bitmap bird = null;
    private LinkedList<Rect> list = new LinkedList<>();
    private Rect dist;

    public EnemyBird(int x, int y, Resources resources){
        this.x = x;
        this.y = y;
        bird = BitmapFactory.decodeResource(resources, R.drawable.blacktwitter);
        for(int i = 0; i < 4; i++) {
            list.add(new Rect(i * bird.getHeight(), 0, (i + 1) * bird.getHeight(), bird.getHeight()));
        }

        dist = new Rect(x, y, x + bird.getHeight(), y + bird.getHeight());
    }
    @Override
    public void draw(Canvas canvas) {
        canvas.drawBitmap(bird, list.getFirst(), dist ,new Paint());
        list.addLast(list.getFirst());
        list.removeFirst();
    }

    @Override
    public void move() {
        dist.left -= 10;
        dist.right -= 10;
    }

    public int getCenterX(){
        return dist.centerX();
    }

    public int getCenterY(){
        return dist.centerY();
    }

    @Override
    public int getRadius() {
        return (dist.right - dist.left) / 2;
    }

    @Override
    public boolean intersect(Unit unit) {
        int dx = Math.abs(this.getCenterX() - unit.getCenterX());
        int dy = Math.abs(this.getCenterY() - unit.getCenterY());
        int l = (int)Math.sqrt(dx * dx + dy * dy);

        if(l > this.getRadius() + unit.getRadius()){
            return false;
        } else {
            return true;
        }
    }
}
