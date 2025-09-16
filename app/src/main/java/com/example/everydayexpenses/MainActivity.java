package com.example.everydayexpenses;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    Button STaxButton, SSButton, SCButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        STaxButton = (Button) findViewById(R.id.STaxButton);
        SSButton = (Button) findViewById(R.id.SSButton);
        SCButton = (Button) findViewById(R.id.SCButton);

        STaxButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openShoppingTaxActivity();
            }
        });

        SSButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openSavingSpendingActivity();
            }
        });

        SCButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openSavingCountdownActivity();
            }
        });

    }

    public void openShoppingTaxActivity() {
        Intent intent = new Intent(this, ShoppingTaxActivity.class);
        startActivity(intent);
    }

    public void openSavingSpendingActivity() {
        Intent intent = new Intent(this, SavingSpendingActivity.class);
        startActivity(intent);
    }

    public void openSavingCountdownActivity() {
        Intent intent = new Intent(this, SavingsCountdownActivity.class);
        startActivity(intent);
    }
}