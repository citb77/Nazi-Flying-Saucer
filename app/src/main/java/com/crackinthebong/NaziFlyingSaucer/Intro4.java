package com.crackinthebong.NaziFlyingSaucer;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class Intro4 extends Activity {

    Button nextbutton, previousbutton, skipbutton;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_intro4);

        nextbutton = (Button)findViewById(R.id.tointro5button);
        nextbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Intro4.this, Intro5.class);
                startActivity(i);
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
            }
        });





        previousbutton = (Button)findViewById(R.id.backtointro3button);
        previousbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Intro4.this, Intro3.class);
                startActivity(i);
                overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
            }
        });

        skipbutton = (Button)findViewById(R.id.skip4button);
        skipbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Intro4.this, Game.class);
                startActivity(i);
                overridePendingTransition(R.anim.fade_out,R.anim.fade_in);
            }
        });

    }
}