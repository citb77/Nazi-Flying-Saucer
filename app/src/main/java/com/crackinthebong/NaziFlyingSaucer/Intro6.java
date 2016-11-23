package com.crackinthebong.NaziFlyingSaucer;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class Intro6 extends Activity {

    Button nextbutton, previousbutton, skipbutton;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_intro6);

        nextbutton = (Button)findViewById(R.id.tointro7button);
        nextbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Intro6.this, Mission7.class);
                startActivity(i);
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
            }
        });


        previousbutton = (Button)findViewById(R.id.backtointro5button);
        previousbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Intro6.this, Intro5.class);
                startActivity(i);
                overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
            }
        });

        skipbutton = (Button)findViewById(R.id.skip6button);
        skipbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Intro6.this, Mission7.class);
                startActivity(i);
                overridePendingTransition(R.anim.fade_out,R.anim.fade_in);
            }
        });

    }
}