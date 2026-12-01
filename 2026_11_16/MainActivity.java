
package com.example.haselka;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    String wygenerowaneHaslo = "";
    String maleLitery = "abcdefghijklmnopqrstuwxyz";
    String duzeLitery = "ABCDEFGHIJKLMNOPQRSTUWXYZ";
    String znakiSpecjalne = "!@#$%^&*()_+-=";

    Button przyciskGeneruj, przyciskZatwierdz;
    Spinner listaStanowisk;
    EditText poleZnakow, poleImienia, poleNazwiska;
    CheckBox wyborLiter, wyborCyfr, wyborZnakow;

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

        listaStanowisk = findViewById(R.id.spinner);

        String[] dostepneStanowiska = getResources().getStringArray(R.array.stanowisko);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                dostepneStanowiska
        );

        listaStanowisk.setAdapter(adapter);

        przyciskGeneruj = findViewById(R.id.btnHaslo);
        przyciskZatwierdz = findViewById(R.id.btnZatwierdz);

        poleZnakow = findViewById(R.id.txtZnaki);
        wyborLiter = findViewById(R.id.cbLitery);
        wyborCyfr = findViewById(R.id.cbCyfry);
        wyborZnakow = findViewById(R.id.cbSpecjalne);

        poleImienia = findViewById(R.id.txtImie);
        poleNazwiska = findViewById(R.id.txtNazwisko);

        przyciskGeneruj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                wygenerowaneHaslo = "";

                Random generator = new Random();

                int liczbaZnakow = Integer.parseInt(poleZnakow.getText().toString());

                if (wyborLiter.isChecked()) {
                    int losowa = generator.nextInt(duzeLitery.length());
                    wygenerowaneHaslo += duzeLitery.charAt(losowa);
                    liczbaZnakow--;
                }

                if (wyborCyfr.isChecked()) {
                    int losowa = generator.nextInt(10);
                    wygenerowaneHaslo += losowa;
                    liczbaZnakow--;
                }

                if (wyborZnakow.isChecked()) {
                    int losowa = generator.nextInt(znakiSpecjalne.length());
                    wygenerowaneHaslo += znakiSpecjalne.charAt(losowa);
                    liczbaZnakow--;
                }

                for (int i = 0; i < liczbaZnakow; i++) {
                    int losowa = generator.nextInt(maleLitery.length());
                    wygenerowaneHaslo += maleLitery.charAt(losowa);
                }

                new AlertDialog.Builder(MainActivity.this)
                        .setMessage(wygenerowaneHaslo)
                        .setPositiveButton("OK", null)
                        .show();
            }
        });

        przyciskZatwierdz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                new AlertDialog.Builder(MainActivity.this)
                        .setMessage("Dane pracownika: "
                                + poleImienia.getText() + " "
                                + poleNazwiska.getText() + " "
                                + listaStanowisk.getSelectedItem().toString()
                                + " Hasło: " + wygenerowaneHaslo)
                        .setPositiveButton("OK", null)
                        .show();
            }
        });
    }
}
