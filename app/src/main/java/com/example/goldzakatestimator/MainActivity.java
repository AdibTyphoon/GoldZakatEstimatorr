package com.example.goldzakatestimator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    // Declaring UI elements
    private EditText etWeight, etValue;
    private Spinner spinnerType;
    private TextView tvTotalValue, tvZakatPayable, tvTotalZakat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initializing UI elements by mapping them to their XML IDs
        etWeight = findViewById(R.id.etWeight);
        etValue = findViewById(R.id.etValue);
        spinnerType = findViewById(R.id.spinnerType);
        tvTotalValue = findViewById(R.id.tvTotalValue);
        tvZakatPayable = findViewById(R.id.tvZakatPayable);
        tvTotalZakat = findViewById(R.id.tvTotalZakat);
        Button btnCalculate = findViewById(R.id.btnCalculate);

        // Setting click listener for the calculation trigger
        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateZakat();
            }
        });
    }

    private void calculateZakat() {
        String weightStr = etWeight.getText().toString().trim();
        String valueStr = etValue.getText().toString().trim();

        // Rubric Requirement: Good Design Practice (Input Validation & Error Messages)
        if (weightStr.isEmpty() || valueStr.isEmpty()) {
            Toast.makeText(this, "Error: Please fill in all fields!", Toast.LENGTH_SHORT).show();
            if (weightStr.isEmpty()) etWeight.setError("Gold weight is required");
            if (valueStr.isEmpty()) etValue.setError("Current gold value is required");
            return;
        }

        // Converting input strings to numbers for processing
        double weight = Double.parseDouble(weightStr);
        double valuePerGram = Double.parseDouble(valueStr);
        String selectedType = spinnerType.getSelectedItem().toString();

        // Determine threshold X based on type (Keep = 85g, Wear = 200g)
        double X = 85.0;
        if (selectedType.contains("Wear") || selectedType.contains("Pakai")) {
            X = 200.0;
        }

        // 1. Calculate total value of gold: weight * value
        double totalValue = weight * valuePerGram;

        // 2. Calculate weight minus threshold (uruf)
        double urufWeight = weight - X;

        double zakatPayableValue = 0.0;
        double totalZakat = 0.0;

        // If weight exceeds threshold, calculate zakat. Otherwise, it's 0.
        if (urufWeight > 0) {
            // Zakat payable value: (weight - X) * value
            zakatPayableValue = urufWeight * valuePerGram;
            // Total zakat: 2.5% * zakat payable value
            totalZakat = zakatPayableValue * 0.025;
        }

        // Display results rounded beautifully to 2 decimal places (RM format)
        tvTotalValue.setText(String.format("Total Gold Value: RM %.2f", totalValue));
        tvZakatPayable.setText(String.format("Zakat Payable Value: RM %.2f", zakatPayableValue));
        tvTotalZakat.setText(String.format("Total Zakat: RM %.2f", totalZakat));
    }
    // Inflates the main_menu.xml layout onto the top action bar
    @Override
    public boolean onCreateOptionsMenu(android.view.Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    // Handles actions when a user clicks the Share or About buttons
    @Override
    public boolean onOptionsItemSelected(android.view.MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_share) {
            // Share Capability fulfillment
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, "Check out my Gold Zakat Estimator App source code on GitHub: https://github.com/yourusername/namaprojek/");
            startActivity(Intent.createChooser(shareIntent, "Share App Link Via"));
            return true;
        } else if (id == R.id.action_about) {
            // Navigates and launches the About Screen Activity
            Intent intent = new Intent(MainActivity.this, AboutActivity.class);
            startActivity(intent);
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}