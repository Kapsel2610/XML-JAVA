package com.example.rozmiary;

import android.os.Bundle;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView txtRozmiar, txtCytat;
    SeekBar seekBar;
    Button btnZmien;

    String[] cytaty = {"Dzień dobry", "Good morning", "Buenos dias"};

    int numer = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtRozmiar = findViewById(R.id.txtRozmiar);
        txtCytat = findViewById(R.id.txtCytat);
        seekBar = findViewById(R.id.seekBar);
        btnZmien = findViewById(R.id.btnZmien);

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                txtRozmiar.setText("Rozmiar: " + progress);
                txtCytat.setTextSize(progress);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });

        btnZmien.setOnClickListener(v -> {
            numer++;

            if (numer == 3) {
                numer = 0;
            }

            txtCytat.setText(cytaty[numer]);
        });
    }
}
