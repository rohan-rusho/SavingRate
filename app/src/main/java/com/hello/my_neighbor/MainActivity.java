package com.hello.my_neighbor;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

public class MainActivity extends AppCompatActivity {

    private EditText editTextIncome, editTextSavings;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textSavingRateResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextIncome = findViewById(R.id.editTextIncome);
        editTextSavings = findViewById(R.id.editTextSavings);
        btnCalculate = findViewById(R.id.btnCalculateSavingRate);
        btnCopy = findViewById(R.id.btnCopySavingRate);
        btnShare = findViewById(R.id.btnShareSavingRate);
        btnReset = findViewById(R.id.btnResetSavingRate);
        resultCard = findViewById(R.id.resultCardSavingRate);
        textSavingRateResult = findViewById(R.id.textSavingRateResult);

        resultCard.setVisibility(View.VISIBLE);
        textSavingRateResult.setText("Saving % will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateSavingRate();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateSavingRate() {
        String incomeStr = editTextIncome.getText().toString().trim();
        String savingsStr = editTextSavings.getText().toString().trim();

        if (incomeStr.isEmpty() || savingsStr.isEmpty()) {
            Toast.makeText(this, "Enter income and savings.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double income = Double.parseDouble(incomeStr);
            double savings = Double.parseDouble(savingsStr);
            if (income <= 0) {
                resultText = "Income must be positive.";
            } else {
                double rate = (savings / income) * 100.0;
                resultText = String.format("Saving rate: %.2f%%", rate);
            }
            textSavingRateResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("SavingRate Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextIncome.setText("");
        editTextSavings.setText("");
        resultText = "";
        textSavingRateResult.setText("Saving % will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}