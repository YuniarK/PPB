package com.bensae.ppb3;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class PersegiActivity extends AppCompatActivity {

    private PersegiActivity mPersegiActivity = PersegiActivity.this;
    private EditText etSisi;
    private int sisi, luas, keliling;
    private Button btnHitung;
    private LinearLayout result;
    private TextView tvLuas, tvKeliling;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_persegi);

        getSupportActionBar().setTitle("PERSEGI");

        etSisi = findViewById(R.id.etSisi);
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
                    luas = sisi * sisi;
                    keliling = sisi + sisi + sisi + sisi;
                    tvLuas.setText("" + luas);
                    tvKeliling.setText("" + keliling);
                    result.setVisibility(View.VISIBLE);

                }catch (Exception e){
                    e.printStackTrace();
                    Toast.makeText(mPersegiActivity, "Ups.. inputan tidak valid", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }
}