package com.example.grawkoci;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {
    private Button btnRzuc, btnReset;
    private ImageView[] kosci = new ImageView[5];
    private TextView tvWynikLosowania;
    private TextView tvWynikGry;
    private int wynikGry = 0;
    private Random random = new Random();
    private int[] obrazkiKosci = {
            R.drawable.k1,
            R.drawable.k2,
            R.drawable.k3,
            R.drawable.k4,
            R.drawable.k5,
            R.drawable.k6
    };
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        btnRzuc = findViewById(R.id.btnRzuc);
        btnReset = findViewById(R.id.btnReset);
        tvWynikLosowania = findViewById(R.id.tvWynikLosowania);
        tvWynikGry = findViewById(R.id.tvWynikGry);
        kosci[0] = findViewById(R.id.kosc1);
        kosci[1] = findViewById(R.id.kosc2);
        kosci[2] = findViewById(R.id.kosc3);
        kosci[3] = findViewById(R.id.kosc4);
        kosci[4] = findViewById(R.id.kosc5);
        btnRzuc.setOnClickListener(v -> rzucKosciami());
        btnReset.setOnClickListener(v -> resetujWynik());
    }
    private void rzucKosciami() {
        int[] wyniki = new int[5];
        int[] licznik = new int[7];
        for (int i = 0; i < 5; i++) {
            wyniki[i] = random.nextInt(6) + 1;
            kosci[i].setImageResource(
                    obrazkiKosci[wyniki[i] - 1]
            );
            licznik[wyniki[i]]++;
        }
        int wynikLosowania = 0;
        for (int i = 1; i <= 6; i++) {

            if (licznik[i] >= 2) {
                wynikLosowania += i * licznik[i];
            }
        }
        wynikGry += wynikLosowania;
        tvWynikLosowania.setText(
                "Wynik tego losowania: " + wynikLosowania
        );
        tvWynikGry.setText(
                "Wynik gry: " + wynikGry
        );
    }
    private void resetujWynik() {
        wynikGry = 0;
        tvWynikLosowania.setText(
                "Wynik tego losowania: 0"
        );
        tvWynikGry.setText(
                "Wynik gry: 0"
        );
        for (int i = 0; i < 5; i++) {
            kosci[i].setImageResource(R.drawable.question);
        }
    }
}
