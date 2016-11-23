package com.crackinthebong.NaziFlyingSaucer;

import android.app.Activity;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;


public class Splash extends Activity {

    /** Duration of wait **/
    private final int SPLASH_DISPLAY_LENGTH = 5000;
    MediaPlayer music;
    /** Called when the activity is first created. */
    @Override
    public void onCreate(Bundle icicle) {
        music=MediaPlayer.create(Splash.this,R.raw.startmusic);
        music.start();
        super.onCreate(icicle);
        setContentView(R.layout.splash);

        ImageView img = (ImageView)findViewById(R.id.imageView);
        Animation animation = AnimationUtils.loadAnimation(getApplicationContext(),R.anim.splashscreenanimation);
        img.setAnimation(animation);

        animation.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {

            }

            @Override
            public void onAnimationEnd(Animation animation) {
                //When you want delay some time
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                //When animate finish, load main activity
                finish();
                startActivity(new Intent(getApplicationContext(), MainMenu.class));
            }

            @Override
            public void onAnimationRepeat(Animation animation) {

            }
        });
    }
}
