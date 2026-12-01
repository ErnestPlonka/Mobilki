package com.example.suwaczki;

import android.animation.ArgbEvaluator;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    View podglad;

    TextView zapisKoloru, czerwonyTekst, zielonyTekst, niebieskiTekst;
    SeekBar czerwonySuwak, zielonySuwak, niebieskiSuwak;
    Button zapiszPrzycisk;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        podglad = findViewById(R.id.kolor);
        zapisKoloru = findViewById(R.id.txtKolorZapis);
        czerwonyTekst = findViewById(R.id.txtRVal);
        zielonyTekst = findViewById(R.id.txtGVal);
        niebieskiTekst = findViewById(R.id.txtBVal);

        czerwonySuwak = findViewById(R.id.seekBarR);
        zielonySuwak = findViewById(R.id.seekBarG);
        niebieskiSuwak = findViewById(R.id.seekBarB);

        zapiszPrzycisk = findViewById(R.id.btnPobierz);

        czerwonySuwak.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
                int czerwony = czerwonySuwak.getProgress();
                int zielony = zielonySuwak.getProgress();
                int niebieski = niebieskiSuwak.getProgress();

                czerwonyTekst.setText(String.valueOf(czerwony));
                zielonyTekst.setText(String.valueOf(zielony));
                niebieskiTekst.setText(String.valueOf(niebieski));

                podglad.setBackgroundColor(Color.rgb(czerwony, zielony, niebieski));
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });

        zielonySuwak.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
                int czerwony = czerwonySuwak.getProgress();
                int zielony = zielonySuwak.getProgress();
                int niebieski = niebieskiSuwak.getProgress();

                czerwonyTekst.setText(String.valueOf(czerwony));
                zielonyTekst.setText(String.valueOf(zielony));
                niebieskiTekst.setText(String.valueOf(niebieski));

                podglad.setBackgroundColor(Color.rgb(czerwony, zielony, niebieski));
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });

        niebieskiSuwak.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
                int czerwony = czerwonySuwak.getProgress();
                int zielony = zielonySuwak.getProgress();
                int niebieski = niebieskiSuwak.getProgress();

                czerwonyTekst.setText(String.valueOf(czerwony));
                zielonyTekst.setText(String.valueOf(zielony));
                niebieskiTekst.setText(String.valueOf(niebieski));

                podglad.setBackgroundColor(Color.rgb(czerwony, zielony, niebieski));
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });

        zapiszPrzycisk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int czerwony = czerwonySuwak.getProgress();
                int zielony = zielonySuwak.getProgress();
                int niebieski = niebieskiSuwak.getProgress();

                zapisKoloru.setBackgroundColor(Color.rgb(czerwony, zielony, niebieski));
                zapisKoloru.setText(String.format("%d, %d, %d", czerwony, zielony, niebieski));
            }
        });
    }
}
