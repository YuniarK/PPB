package com.bensae.ppb3;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;

public class MainActivity extends AppCompatActivity {
    private MainActivity mMainActivity = MainActivity.this;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ((LinearLayout) findViewById(R.id.persegi)).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(mMainActivity, PersegiActivity.class));
            }
        });

        ((LinearLayout) findViewById(R.id.lingkaran)).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(mMainActivity, LingkaranActivity.class));
            }
        });

        ((LinearLayout) findViewById(R.id.segitiga)).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(mMainActivity, SegitigaActivity.class));
            }
        });

        ((LinearLayout) findViewById(R.id.kubus)).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(mMainActivity, KubusActivity.class));
            }
        });
    }
}