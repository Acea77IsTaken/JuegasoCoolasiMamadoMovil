package com.example.epicgameadventures;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ProgressBar progressBar;
    TextView confirmacion;
    Handler handler = new Handler(Looper.getMainLooper());

    ImageView dagas, botas, cola, hombreras, goobo, oshitgun;
    Button btndagas, btnbotas, btncola, btnhombreras, btngoobo, btnoshitgun;

    boolean compradas[] = new boolean[5];

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        progressBar = findViewById(R.id.progressDlc);
        confirmacion = findViewById(R.id.confirmacion);

        dagas = findViewById(R.id.dagasequip);
        botas = findViewById(R.id.fresheskicksequip);
        cola = findViewById(R.id.colaequip);
        hombreras = findViewById(R.id.hombreras);
        goobo = findViewById(R.id.goobo);
        oshitgun = findViewById(R.id.oshitgun);

        btndagas = findViewById(R.id.btndagas);
        btnbotas = findViewById(R.id.btnbotas);
        btncola = findViewById(R.id.btncola);
        btnhombreras = findViewById(R.id.btnhombreras);
        btngoobo = findViewById(R.id.btngoobo);
        btnoshitgun = findViewById(R.id.btnohshitgun);


        progressBar.setVisibility(View.INVISIBLE);

        btndagas.setOnClickListener(v -> comprarItem(0, dagas));
        btnbotas.setOnClickListener(v -> comprarItem(1, botas));
        btncola.setOnClickListener(v -> comprarItem(2, cola));
        btnhombreras.setOnClickListener(v -> comprarItem(3, hombreras));
        btngoobo.setOnClickListener(v -> comprarItem(4, goobo));

        btnoshitgun.setOnClickListener(v -> {
            if (todasCompradas()) {
                comprarItemFinal(oshitgun);
            } else {
                confirmacion.setText("Primero compra todo lo demás");
            }
        });
    }

    private void comprarItem(int index, ImageView img) {
        if (compradas[index]) return;

        progressBar.setProgress(0);
        progressBar.setVisibility(View.VISIBLE);
        confirmacion.setText("Comprando... 0%");

        Thread thread = new Thread(() -> {
            try {
                for (int i = 1; i <= 100; i++) {
                    Thread.sleep(30);
                    int progress = i;
                    handler.post(() -> {
                        progressBar.setProgress(progress);
                        confirmacion.setText("Comprando... " + progress + "%");
                    });
                }
                handler.post(() -> {
                    img.setVisibility(View.VISIBLE);
                    compradas[index] = true;
                    confirmacion.setText("Item comprado");
                    progressBar.setVisibility(View.INVISIBLE);
                });
            } catch (Exception e) {}
        });
        thread.start();
    }

    private void comprarItemFinal(ImageView img) {
        if (img.getVisibility() == View.VISIBLE) return;

        progressBar.setProgress(0);
        progressBar.setVisibility(View.VISIBLE);
        confirmacion.setText("Comprando arma definitiva... 0%");

        Thread thread = new Thread(() -> {
            try {
                for (int i = 1; i <= 100; i++) {
                    Thread.sleep(30);
                    int progress = i;
                    handler.post(() -> {
                        progressBar.setProgress(progress);
                        confirmacion.setText("Comprando arma definitiva... " + progress + "%");
                    });
                }
                handler.post(() -> {
                    img.setVisibility(View.VISIBLE);
                    confirmacion.setText("OH SHIT ITS GOT A GUN!");
                    progressBar.setVisibility(View.INVISIBLE);
                });
            } catch (Exception e) {}
        });
        thread.start();
    }

    private boolean todasCompradas() {
        for (boolean b : compradas) {
            if (!b) return false;
        }
        return true;
    }
}