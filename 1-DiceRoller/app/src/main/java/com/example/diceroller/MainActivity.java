package com.example.diceroller;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.diceroller.databinding.ActivityMainBinding;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    public static ActivityMainBinding mainBinding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        mainBinding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(mainBinding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        mainBinding.rollButton.setOnClickListener(view -> {
            Random random = new Random();
            int number = random.nextInt(6) + 1;

            if (number == 1) {
                mainBinding.diceImage.setImageResource(R.drawable.dice_1);
            } else if (number == 2) {
                mainBinding.diceImage.setImageResource(R.drawable.dice_2);
            } else if (number == 3) {
                mainBinding.diceImage.setImageResource(R.drawable.dice_3);
            } else if (number == 4) {
                mainBinding.diceImage.setImageResource(R.drawable.dice_4);
            } else if (number == 5) {
                mainBinding.diceImage.setImageResource(R.drawable.dice_5);
            } else {
                mainBinding.diceImage.setImageResource(R.drawable.dice_6);
            }
        });
    }
}
