package com.example.affirmations;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.affirmations.databinding.ActivityMainBinding;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    public static ActivityMainBinding mainBinding;

    private ArrayList<Affirmation> affirmations = new ArrayList<>();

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

        affirmations.add(new Affirmation(R.drawable.image1, "I am strong."));
        affirmations.add(new Affirmation(R.drawable.image2, "I believe in myself."));
        affirmations.add(new Affirmation(R.drawable.image3, "Each day is a new opportunity to grow."));
        affirmations.add(new Affirmation(R.drawable.image1, "I can learn anything step by step."));
        affirmations.add(new Affirmation(R.drawable.image2, "I am proud of how far I have come."));
        affirmations.add(new Affirmation(R.drawable.image3, "Small steps lead to big results."));
        affirmations.add(new Affirmation(R.drawable.image1, "I stay calm when things get hard."));
        affirmations.add(new Affirmation(R.drawable.image2, "My mistakes help me improve."));
        affirmations.add(new Affirmation(R.drawable.image3, "Today I will do my best."));

        AffirmationAdapter adapter = new AffirmationAdapter(this, affirmations);
        mainBinding.recyclerView.setAdapter(adapter);
        mainBinding.recyclerView.setLayoutManager(new LinearLayoutManager(this));
    }
}
