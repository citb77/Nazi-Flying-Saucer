package com.crackinthebong.NaziFlyingSaucer;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class Intro3 extends Activity {

    Button next3button, previous3button, skip3button;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_intro3);

        next3button = (Button)findViewById(R.id.tointro4button);
        next3button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Intro3.this, Intro4.class);
                startActivity(i);
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
            }
        });





        previous3button = (Button)findViewById(R.id.backtointro2button);
        previous3button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Intro3.this, Intro2.class);
                startActivity(i);
                overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
            }
        });

        skip3button = (Button)findViewById(R.id.skip3button);
        skip3button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Intro3.this, Game.class);
                startActivity(i);
                overridePendingTransition(R.anim.fade_out,R.anim.fade_in);
            }
        });

    }
}
