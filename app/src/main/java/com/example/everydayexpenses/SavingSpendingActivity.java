package com.example.everydayexpenses;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import java.text.DecimalFormat;

public class SavingSpendingActivity extends AppCompatActivity {

    Button back;

    double moneyGainedD = 0;
    int savingPerD = 0;
    int spendingPerD = 0;

    double spendingTotal = 0;
    double savingTotal = 0;

    TextView saveTotal, spendTotal, errorText;

    EditText moneyGainedInput, savingPerInput, spendingPerInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_saving_spending);

        back = findViewById(R.id.SShome);
        moneyGainedInput = findViewById(R.id.moneyGained);
        savingPerInput = findViewById(R.id.savingPer);
        spendingPerInput = findViewById(R.id.spendingPer);
        errorText = findViewById(R.id.errorText2);

        saveTotal = findViewById(R.id.saveTotal);
        spendTotal = findViewById(R.id.spendTotal);

        errorText.setText("Please enter inputs!");

        moneyGainedInput.addTextChangedListener(new TextWatcher() {

            public void afterTextChanged(Editable s) {
                calculateTotal();
            }

            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                calculateTotal();
            }

            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateTotal();
            }
        });

        savingPerInput.addTextChangedListener(new TextWatcher() {

            public void afterTextChanged(Editable s) {
                calculateTotal();
                //calculateSpendingPer();
            }

            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                calculateTotal();

            }

            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateTotal();

            }
        });

        spendingPerInput.addTextChangedListener(new TextWatcher() {

            public void afterTextChanged(Editable s) {
                calculateTotal();
                //calculateSavingPer();
            }

            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                calculateTotal();

            }

            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }
        });

        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                goHome();
            }
        });
    }

    /* private void calculateSavingPer() {
        String spendingAmt = spendingPerInput.getText().toString();

        try {
            spendingPerD = Double.parseDouble(spendingAmt);

            double savingPer = 100 - spendingPerD;
            savingPerInput.setText(String.valueOf(savingPer));
        }
        catch(NumberFormatException ex) {
            return;
        }
    }

    private void calculateSpendingPer() {
        String savingAmt = savingPerInput.getText().toString();

        try {
            savingPerD = Double.parseDouble(savingAmt);

            double spendingPer = 100 - savingPerD;
            savingPerInput.setText(String.valueOf(spendingPer));
        }
        catch(NumberFormatException ex) {
            return;
        }
    }
*/

    private static DecimalFormat df = new DecimalFormat("0.00");

    private void calculateTotal() {

        if (spendingPerInput.toString().isEmpty() || savingPerInput.toString().isEmpty() || moneyGainedInput.toString().isEmpty()) {
            errorText.setText("Please enter inputs!");
        } else {
            errorText.setText("");

            String spendingAmt = spendingPerInput.getText().toString();
            String savingAmt = savingPerInput.getText().toString();
            String moneyAmt = moneyGainedInput.getText().toString();

            try {
                spendingPerD = Integer.parseInt(spendingAmt);
                savingPerD = Integer.parseInt(savingAmt);
                moneyGainedD = Double.parseDouble(moneyAmt);

                savingTotal = moneyGainedD * (savingPerD * 0.01);
                String savinTotal = df.format(savingTotal);
                saveTotal.setText(savinTotal);

                spendingTotal = moneyGainedD * (spendingPerD * 0.01);
                String spendinTotal = df.format(spendingTotal);
                spendTotal.setText(spendinTotal);
            }
            catch(NumberFormatException ex) {
                return;
            }

        }
    }

    private void goHome() {
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
        finish();
    }
}