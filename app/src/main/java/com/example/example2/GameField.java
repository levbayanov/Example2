package com.example.example2;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.Random;

public class GameField extends View {

    protected Bird bird;
    protected EnemyBird enemyBird;
    protected Context context;
    protected Random random = new Random();
    private int score;
    class GameTimer extends CountDownTimer{

        public GameTimer(long countDownInterval) {
            super(Integer.MAX_VALUE, countDownInterval);
        }

        @Override
        public void onTick(long millisUntilFinished) {
            if(enemyBird.getCenterX() < -100){
                enemyBird = new EnemyBird(1000, random.nextInt(800), getResources());
            }
            if(bird.intersect(enemyBird)){
                enemyBird = new EnemyBird(1000, random.nextInt(800), getResources());
                score++;
            }
            bird.move();
            enemyBird.move();
            invalidate();
        }

        @Override
        public void onFinish() {
        }
    }

    public GameField(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.context = context;
        new GameTimer(30).start();
    }

    @Override
    protected void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);
        bird.draw(canvas);
        enemyBird.draw(canvas);
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        bird.setXY((int)event.getX(), (int)event.getY());
        return true;
    }

    public void pause(){
        SharedPreferences sp = context.getSharedPreferences("BIRD", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sp.edit();
        editor.putInt("BirdX", bird.getCenterX());
        editor.putInt("BirdY", bird.getCenterY());
        editor.commit();
    }

    public void resume(){
        SharedPreferences sp = context.getSharedPreferences("BIRD", Context.MODE_PRIVATE);
        bird = new Bird(sp.getInt("BirdX", 300),
                sp.getInt("BirdY", 300), getResources());
        bird.setXY(sp.getInt("BirdX", 300), sp.getInt("BirdY", 300));
        enemyBird = new EnemyBird(1000, 500, getResources());

    }

    public int getScore() {
        return score;
    }
}
