package com.crackinthebong.NaziFlyingSaucer;

/**
 * Created by vb on 9/9/2016.
 */
import java.util.List;

import android.graphics.Bitmap;

import android.graphics.Canvas;



public class TempSprite2 {

    private float x;

    private float y;

    private Bitmap bmp;

    private int life = 15;

    private List<TempSprite2> temps;



    public TempSprite2(List<TempSprite2> temps, GameView2 gameView, float x,

                      float y, Bitmap bmp) {

        this.x = Math.min(Math.max(x - bmp.getWidth() / 2, 0),

                gameView.getWidth() - bmp.getWidth());

        this.y = Math.min(Math.max(y - bmp.getHeight() / 2, 0),

                gameView.getHeight() - bmp.getHeight());

        this.bmp = bmp;

        this.temps = temps;

    }



    public void onDraw(Canvas canvas) {

        update();

        canvas.drawBitmap(bmp, x, y, null);

    }



    private void update() {

        if (--life < 1) {

            temps.remove(this);

        }

    }

}