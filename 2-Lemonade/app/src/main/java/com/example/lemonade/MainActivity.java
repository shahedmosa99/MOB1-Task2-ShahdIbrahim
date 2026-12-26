package com.example.lemonade;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.lemonade.databinding.ActivityMainBinding;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    public static ActivityMainBinding mainBinding;

    private int step = 1;
    private int squeezeCount = 0;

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

        mainBinding.lemonImage.setOnClickListener(view -> {
            if (step == 1) {
                Random random = new Random();
                squeezeCount = random.nextInt(3) + 2;
                step = 2;
                mainBinding.lemonImage.setImageResource(R.drawable.lemon_squeeze);
                mainBinding.lemonText.setText(R.string.tap_lemon);
            } else if (step == 2) {
                squeezeCount = squeezeCount - 1;
                if (squeezeCount == 0) {
                    step = 3;
                    mainBinding.lemonImage.setImageResource(R.drawable.lemon_drink);
                    mainBinding.lemonText.setText(R.string.tap_drink);
                }
            } else if (step == 3) {
                step = 4;
                mainBinding.lemonImage.setImageResource(R.drawable.lemon_restart);
                mainBinding.lemonText.setText(R.string.tap_glass);
            } else {
                step = 1;
                mainBinding.lemonImage.setImageResource(R.drawable.lemon_tree);
                mainBinding.lemonText.setText(R.string.tap_tree);
            }
        });
    }
}
