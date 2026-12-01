package com.example.poczta;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    RadioButton wyborPocztowka, wyborList, wyborPaczka;
    Button przyciskSprawdz, przyciskZatwierdz;
    TextView wyswietlonaCena;
    EditText poleUlica, poleKod, poleMiasto;
    float cena;
    ImageView podgladPrzesylki;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        wyborPocztowka = findViewById(R.id.pocztowka);
        wyborList = findViewById(R.id.list);
        wyborPaczka = findViewById(R.id.paczka);

        przyciskSprawdz = findViewById(R.id.sprawdz);
        przyciskZatwierdz = findViewById(R.id.zatwierdz);

        wyswietlonaCena = findViewById(R.id.cena);

        poleUlica = findViewById(R.id.ulica);
        poleKod = findViewById(R.id.kod);
        poleMiasto = findViewById(R.id.miasto);

        podgladPrzesylki = findViewById(R.id.obraz);

        przyciskSprawdz.setOnClickListener(v -> {
            if (wyborPocztowka.isChecked()) {
                cena = 1.5f;
                podgladPrzesylki.setImageResource(R.drawable.pocztowka);
            } else if (wyborList.isChecked()) {
                cena = 3.0f;
                podgladPrzesylki.setImageResource(R.drawable.list);
            } else if (wyborPaczka.isChecked()) {
                cena = 10.0f;
                podgladPrzesylki.setImageResource(R.drawable.paczka);
            }

            wyswietlonaCena.setText("Cena: " + cena + " zł");
        });

        przyciskZatwierdz.setOnClickListener(v -> {
            // Obsługa zatwierdzenia danych
        });
    }
}
