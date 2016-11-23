package com.crackinthebong.NaziFlyingSaucer;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;

public class MainMenu extends Activity {

    ImageButton myimagebutton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);


        myimagebutton = (ImageButton) findViewById(R.id.imageButton2);

        myimagebutton.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                Intent intentLoadNewActivity = new Intent(MainMenu.this, Intro1.class);
                startActivity(intentLoadNewActivity);
            }
        });
    }
}