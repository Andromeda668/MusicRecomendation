package com.example.aboutme;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    Spinner spMood;
    Button btnRekomendasi;
    TextView tvHasil, btnInfo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spMood = findViewById(R.id.spMood);
        btnRekomendasi = findViewById(R.id.btnRekomendasi);
        tvHasil = findViewById(R.id.tvHasil);
        btnInfo = findViewById(R.id.btnInfo);

        String[] mood = {"Senang", "Sedih", "Semangat", "Santai"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                mood
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spMood.setAdapter(adapter);

        btnRekomendasi.setOnClickListener(v -> {
            String pilihMood = spMood.getSelectedItem().toString();
            String rekomendasi = "";

            switch (pilihMood) {
                case "Senang":
                    rekomendasi =
                            "🎶 Genre: Pop, Dance\n" +
                                    "Contoh lagu:\n" +
                                    "- Dua Lipa – Levitating\n" +
                                    "- Taylor Swift – Shake It Off";
                    break;

                case "Sedih":
                    rekomendasi =
                            "🎶 Genre: Akustik, Indie\n" +
                                    "Contoh lagu:\n" +
                                    "- Hindia – Secukupnya\n" +
                                    "- Wave to Earth - love.";

                    break;

                case "Semangat":
                    rekomendasi =
                            "🎶 Genre: Rock, Metal\n" +
                                    "Contoh lagu:\n" +
                                    "- Linkin Park – Numb\n" +
                                    "- Bring Me The Horizon – Drown";
                    break;

                case "Santai":
                    rekomendasi =
                            "🎶 Genre: Jazz, Lo-fi\n" +
                                    "Contoh lagu:\n" +
                                    "- Wave to Earth - bad\n" +
                                    "- Keshi – Drunk";
                    break;
            }

            tvHasil.setText(
                    "Mood kamu: " + pilihMood + "\n\n" + "Rekomendasi Musik:\n" + rekomendasi
            );
        });

        btnInfo.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AboutActivity.class);
            startActivity(intent);
        });
    }
}
