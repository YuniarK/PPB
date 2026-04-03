package com.bensae.ppb3;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class KubusActivity extends AppCompatActivity {

    private KubusActivity mPersegiActivity = KubusActivity.this;
    private EditText etRusuk;
    private int rusuk, luasPermukaan, sisi, volume;
    private Button btnHitung;
    private LinearLayout result;
    private TextView tvLuasPermukaan, tvSisi, tvVolume;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kubus);

        getSupportActionBar().setTitle("KUBUS");

        etRusuk = findViewById(R.id.etRusuk);
        btnHitung = findViewById(R.id.btnHitung);
        result = findViewById(R.id.result);
        tvLuasPermukaan = findViewById(R.id.tvLuasPermukaan);
        tvVolume = findViewById(R.id.tvVolume);
        tvSisi = findViewById(R.id.tvSisi);

        result.setVisibility(View.GONE);
        btnHitung.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try{

                    rusuk = Integer.parseInt(etRusuk.getText().toString());

                    sisi = rusuk * rusuk;
                    luasPermukaan = sisi * 6;
                    volume = sisi * rusuk;

                    tvSisi.setText("" + sisi);
                    tvLuasPermukaan.setText("" + luasPermukaan);
                    tvVolume.setText("" + volume);

                    result.setVisibility(View.VISIBLE);

                }catch (Exception e){
                    e.printStackTrace();
                    Toast.makeText(mPersegiActivity, "Ups.. inputan tidak valid", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }
}