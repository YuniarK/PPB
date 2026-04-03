package com.bensae.ppb3;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LingkaranActivity extends AppCompatActivity {

    private LingkaranActivity mLingkaranActivity = LingkaranActivity.this;
    private EditText etJari;
    private int jari, luas, keliling;
    private Button btnHitung;
    private LinearLayout result;
    private TextView tvLuas, tvKeliling;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lingkaran);

        getSupportActionBar().setTitle("LINGKARAN");

        etJari = findViewById(R.id.etJari);
        btnHitung = findViewById(R.id.btnHitung);
        result = findViewById(R.id.result);
        tvLuas = findViewById(R.id.tvLuas);
        tvKeliling = findViewById(R.id.tvKeliling);

        result.setVisibility(View.GONE);
        btnHitung.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try{

                    jari = Integer.parseInt(etJari.getText().toString());
                    luas = 22/7 * (jari * jari);
                    keliling = 22/7 * (2 * jari);
                    tvLuas.setText("" + luas);
                    tvKeliling.setText("" + keliling);
                    result.setVisibility(View.VISIBLE);

                }catch (Exception e){
                    e.printStackTrace();
                    Toast.makeText(mLingkaranActivity, "Ups.. inputan tidak valid", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }
}