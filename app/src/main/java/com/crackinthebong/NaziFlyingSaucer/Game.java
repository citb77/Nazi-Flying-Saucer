package com.crackinthebong.NaziFlyingSaucer;


/**
 * Created by vb on 30.08.2016.
 */
import android.app.Activity;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;


public class Game extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {





        super.onCreate(savedInstanceState);

        //titel deaktivieren
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        //Vollbild
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,WindowManager.LayoutParams.FLAG_FULLSCREEN);

        setContentView(new GamePanel(this));

    }
}
