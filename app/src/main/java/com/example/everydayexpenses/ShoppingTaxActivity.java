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

public class ShoppingTaxActivity extends AppCompatActivity {

    Button back;

    double taxPercent = 0;
    double itemCost = 0;
    double grandTotal = 0;
    TextView GrandTotal, errorText;

    EditText taxInput, costInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_shopping_tax);

        back = (Button) findViewById(R.id.Staxhome);
        taxInput = (EditText) findViewById(R.id.taxInput);
        costInput = (EditText) findViewById(R.id.costInput);
        GrandTotal = (TextView) findViewById(R.id.GrandTotal);
        errorText = (TextView) findViewById(R.id.errorText);

        errorText.setText("Please enter inputs!");

        taxInput.addTextChangedListener(new TextWatcher() {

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

        costInput.addTextChangedListener(new TextWatcher() {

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


        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                goHome();
            }
        });
    }

    private static DecimalFormat df = new DecimalFormat("0.00");

    private void calculateTotal() {

        if (taxInput.toString().isEmpty() || costInput.toString().isEmpty()) {
            errorText.setText("Please enter inputs!");
            grandTotal = 0;
        } else {
            errorText.setText("");

            String taxAmt = taxInput.getText().toString();
            String costAmt = costInput.getText().toString();

            try {
                itemCost = Double.parseDouble(costAmt) + 0;
                taxPercent = Double.parseDouble(taxAmt) + 0;

                System.out.println(itemCost);
                System.out.println(taxPercent);

                grandTotal = itemCost + (itemCost * (taxPercent * 0.01));
                String granderTotal = df.format(grandTotal);
                GrandTotal.setText(granderTotal);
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