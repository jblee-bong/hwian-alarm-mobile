package com.minsudongp.servicerecognition;

import android.Manifest;
import android.content.Intent;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    static final int PERMISSIONS_CALL_PHONE = 1;
    private static final String TAG = "MainTag";

    //Button
    Button btn_start;
    Button btn_stop;

    Button black_btn;

    GridLayout blackGrid;

    ImageView imageView;

    private View     decorView;
    private int    uiOption;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        decorView = getWindow().getDecorView();
        uiOption = getWindow().getDecorView().getSystemUiVisibility();
        if( Build.VERSION.SDK_INT >= Build.VERSION_CODES.ICE_CREAM_SANDWICH )
            uiOption |= View.SYSTEM_UI_FLAG_HIDE_NAVIGATION;
        if( Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN )
            uiOption |= View.SYSTEM_UI_FLAG_FULLSCREEN;
        if( Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT )
            uiOption |= View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY;

        decorView.setSystemUiVisibility( uiOption );

        getWindow().addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);
        requestPermission();
        imageView = (ImageView)findViewById(R.id.imageView);

        btn_start = findViewById(R.id.main_btn);
        btn_start.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(MainActivity.this, "음성인식 시작", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(MainActivity.this, Foreground.class);
                startService(intent);
                imageView.setImageResource(R.drawable.ravo);

            }
        });

        btn_stop = findViewById(R.id.main_delete_btn);
        btn_stop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(MainActivity.this, "음성인식 종료", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(MainActivity.this, Foreground.class);
                stopService(intent);
                imageView.setImageResource(R.drawable.ravo_black);
            }
        });

        blackGrid = findViewById(R.id.blackGrid);
        black_btn = findViewById(R.id.black_btn);
        black_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                blackGrid.setVisibility(View.VISIBLE);
                //액션 바(타이틀 바) 없애기
                ActionBar actionBar = getSupportActionBar();
                actionBar.hide();

            }
        });
    }

    private void requestPermission(){
        if (Build.VERSION.SDK_INT >= 23 && ContextCompat.checkSelfPermission(this,
                Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED){

            ActivityCompat.requestPermissions(
                    this,
                    new String[] {Manifest.permission.RECORD_AUDIO}, 0
            );

        }

        if (ContextCompat.checkSelfPermission(getApplicationContext(), Manifest.permission.CALL_PHONE) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CALL_PHONE}, PERMISSIONS_CALL_PHONE);
        }
    }
}
