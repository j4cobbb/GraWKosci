package com.example.grawkosci;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.Random;

public class MainActivity extends Activity {

    private final Random random = new Random();
    private final int[] diceImages = {
            R.drawable.k1, R.drawable.k2, R.drawable.k3,
            R.drawable.k4, R.drawable.k5, R.drawable.k6
    };

    private ImageView[] diceViews;
    private TextView roundScoreText;
    private TextView totalScoreText;
    private int totalScore = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        diceViews = new ImageView[] {
                findViewById(R.id.dice1),
                findViewById(R.id.dice2),
                findViewById(R.id.dice3),
                findViewById(R.id.dice4),
                findViewById(R.id.dice5)
        };

        roundScoreText = findViewById(R.id.roundScore);
        totalScoreText = findViewById(R.id.totalScore);

        Button rollButton = findViewById(R.id.rollButton);
        Button resetButton = findViewById(R.id.resetButton);

        rollButton.setOnClickListener(v -> rollDice());
        resetButton.setOnClickListener(v -> resetGame());
    }

    private void rollDice() {
        int[] counts = new int[7];
        int[] results = new int[5];

        for (int i = 0; i < results.length; i++) {
            int value = random.nextInt(6) + 1;
            results[i] = value;
            counts[value]++;
            diceViews[i].setImageResource(diceImages[value - 1]);
            diceViews[i].setContentDescription("Kość: " + value);
        }

        int roundScore = 0;
        for (int value = 1; value <= 6; value++) {
            if (counts[value] >= 2) {
                roundScore += value * counts[value];
            }
        }

        totalScore += roundScore;
        roundScoreText.setText("Wynik tego losowania: " + roundScore);
        totalScoreText.setText("Wynik gry: " + totalScore);
    }

    private void resetGame() {
        totalScore = 0;
        roundScoreText.setText("Wynik tego losowania: 0");
        totalScoreText.setText("Wynik gry: 0");

        for (ImageView diceView : diceViews) {
            diceView.setImageResource(R.drawable.question);
            diceView.setContentDescription("Nie wylosowano jeszcze kości");
        }
    }
}
