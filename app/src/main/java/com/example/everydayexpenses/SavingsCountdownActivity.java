package com.example.everydayexpenses;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import java.text.DecimalFormat;

public class SavingsCountdownActivity extends AppCompatActivity {

    Button back;
    Spinner periodSpinner;

    EditText paycheckInput, savingsGoalInput;
    TextView errorText, grandTotal;

    String periodChoice;

    double paycheckAmount;
    double savingGoalAmount;
    double periodDays;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_savings_countdown);

        back = findViewById(R.id.SChome);
        periodSpinner = findViewById(R.id.spinner);
        paycheckInput = findViewById(R.id.paycheck);
        savingsGoalInput = findViewById(R.id.savingsgoalinput);
        errorText = findViewById(R.id.errorText3);
        grandTotal = findViewById(R.id.grandTotal3);

        String[] arrayPeriod = new String[] {
                "Daily", "Weekly", "Bi-Weekly", "Monthly", "Yearly"
        };

        errorText.setText("Please enter inputs!");

        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, arrayPeriod);
        periodSpinner.setAdapter(adapter);

        paycheckInput.addTextChangedListener(new TextWatcher() {

            public void afterTextChanged(Editable s) {
                calculateTotal();
                //updatePeriod();
            }

            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                calculateTotal();
                //updatePeriod();
            }

            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateTotal();
                //updatePeriod();
            }
        });

        savingsGoalInput.addTextChangedListener(new TextWatcher() {

            public void afterTextChanged(Editable s) {
                calculateTotal();
                //updatePeriod();
            }

            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                calculateTotal();
                //updatePeriod();
            }

            public void onTextChanged(CharSequence s, int start, int before, int count) {
                //updatePeriod();
                calculateTotal();
            }
        });

        periodSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                calculateTotal();
                //updatePeriod();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
                calculateTotal();
                //updatePeriod();
            }

        });


        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                goHome();
            }
        });
    }

    private static DecimalFormat df = new DecimalFormat("0.00");

    private void calculateTotal() {

        if (paycheckInput.toString().isEmpty() || savingsGoalInput.toString().isEmpty()) {
            errorText.setText("Please enter inputs!");
        } else {
            errorText.setText("");

            String paycheckAmt = paycheckInput.getText().toString();
            periodChoice = periodSpinner.getSelectedItem().toString();
            String goalAmt = savingsGoalInput.getText().toString();

            try {
                paycheckAmount = Double.parseDouble(paycheckAmt);
                savingGoalAmount = Double.parseDouble(goalAmt);

                double totalPaychecks = savingGoalAmount / paycheckAmount;
                String totalerPaychecks = df.format(totalPaychecks);

                /* switch (periodChoice) {
                    case "Daily": {
                        periodDays = 1;
                        break;
                    } case "Weekly": {
                        periodDays = 7;
                        break;
                    } case "Bi-Weekly": {
                        periodDays = 14;
                        break;
                    } case "Monthly": {
                        periodDays = 30.5;
                        break;
                    } case "Yearly": {
                        periodDays = 365;
                        break;
                    }
                } */

                System.out.println(periodChoice);
                System.out.println(totalPaychecks);
                System.out.println(periodDays);

                if (periodChoice.matches("Daily")) {
                    periodDays = 1;
                } else if (periodChoice.matches("Weekly")) {
                    periodDays = 7;
                } else if (periodChoice == "Bi-Weekly") {
                    periodDays = 14;
                } else if (periodChoice == "Monthly") {
                    periodDays = 30.5;
                } else if (periodChoice == "Yearly") {
                    periodDays = 365;
                } else {

                }

                double totalDays = totalPaychecks * periodDays;
                String totalerDays = df.format(totalDays);
                grandTotal.setText(totalerPaychecks + " Paychecks / ~" + totalerDays + " Days.");
            }
            catch(NumberFormatException ex) {
                return;
            }

        }
    }

    /* private void updatePeriod() {
        switch (periodChoice) {
            case "Daily": {
                periodDays = 1;
                break;
            } case "Weekly": {
                periodDays = 7;
                break;
            } case "Bi-Weekly": {
                periodDays = 14;
                break;
            } case "Monthly": {
                periodDays = 30.5;
                break;
            } case "Yearly": {
                periodDays = 365;
                break;
            }
        }
    } */

    private void goHome() {
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
        finish();
    }
}