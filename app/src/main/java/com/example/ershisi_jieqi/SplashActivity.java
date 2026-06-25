package com.example.ershisi_jieqi;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;

import com.example.ershisi_jieqi.data.PreferenceManager;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                PreferenceManager pm = PreferenceManager.getInstance(SplashActivity.this);
                Intent intent;
                if (pm.isLoggedIn()) {
                    intent = new Intent(SplashActivity.this, MainActivity.class);
                    intent.putExtra("username", pm.getCurrentUsername());
                } else {
                    intent = new Intent(SplashActivity.this, LoginActivity.class);
                }
                startActivity(intent);
                finish();
            }
        }, 2000);
    }
}
