package com.crackinthebong.NaziFlyingSaucer;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class Intro2 extends Activity {
    Button next2button, previousbutton, skip2button;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_intro2);

        next2button = (Button)findViewById(R.id.tointro3button);
        next2button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Intro2.this, Intro3.class);
                startActivity(i);
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
            }
        });



        previousbutton = (Button)findViewById(R.id.backtointro1button);
        previousbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Intro2.this, Intro1.class);
                startActivity(i);
                overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
            }
        });

        skip2button = (Button)findViewById(R.id.skip2button);
        skip2button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Intro2.this, Game.class);
                startActivity(i);
                overridePendingTransition(R.anim.fade_out,R.anim.fade_in);
            }
        });

    }
}
