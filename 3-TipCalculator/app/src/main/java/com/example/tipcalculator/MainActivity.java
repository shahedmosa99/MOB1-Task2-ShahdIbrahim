package com.example.tipcalculator;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.tipcalculator.databinding.ActivityMainBinding;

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

        TextWatcher textWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateTip();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        };
        mainBinding.billInput.addTextChangedListener(textWatcher);
        mainBinding.percentInput.addTextChangedListener(textWatcher);

        mainBinding.roundSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            calculateTip();
        });

        calculateTip();
    }

    private void calculateTip() {
        String billText = mainBinding.billInput.getText().toString();
        String percentText = mainBinding.percentInput.getText().toString();

        if (billText.isEmpty() || billText.equals(".")) {
            billText = "0";
        }
        if (percentText.isEmpty() || percentText.equals(".")) {
            percentText = "0";
        }

        double bill = Double.parseDouble(billText);
        double percent = Double.parseDouble(percentText);
        double tip = bill * percent / 100;

        if (mainBinding.roundSwitch.isChecked()) {
            tip = Math.ceil(tip);
        }
        mainBinding.tipText.setText(getString(R.string.tip_amount, tip));
    }
}
