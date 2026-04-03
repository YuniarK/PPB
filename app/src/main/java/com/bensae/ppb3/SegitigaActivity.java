package com.bensae.ppb3;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SegitigaActivity extends AppCompatActivity {

    private SegitigaActivity mSegitigaActivity = SegitigaActivity.this;
    private EditText etSisi, etAlas, etTinggi;
    private int sisi, alas, tinggi, luas, keliling;
    private Button btnHitung;
    private LinearLayout result;
    private TextView tvLuas, tvKeliling;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_segitiga);

        getSupportActionBar().setTitle("SEGITIGA");

        etSisi = findViewById(R.id.etSisi);
        etAlas = findViewById(R.id.etAlas);
        etTinggi = findViewById(R.id.etTinggi);
        btnHitung = findViewById(R.id.btnHitung);
        result = findViewById(R.id.result);
        tvLuas = findViewById(R.id.tvLuas);
        tvKeliling = findViewById(R.id.tvKeliling);

        result.setVisibility(View.GONE);
        btnHitung.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try{

                    sisi = Integer.parseInt(etSisi.getText().toString());
                    alas = Integer.parseInt(etAlas.getText().toString());
                    tinggi = Integer.parseInt(etTinggi.getText().toString());

                    luas = alas * tinggi / 2;
                    keliling = sisi + sisi + sisi;
                    tvLuas.setText("" + luas);
                    tvKeliling.setText("" + keliling);
                    result.setVisibility(View.VISIBLE);

                }catch (Exception e){
                    e.printStackTrace();
                    Toast.makeText(mSegitigaActivity, "Ups.. inputan tidak valid", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }
}