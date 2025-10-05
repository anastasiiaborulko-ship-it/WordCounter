package com.example.wordcounter;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private EditText editTextInput;
    private Spinner spinnerMetric;
    private TextView textViewResult;
    private Button buttonCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextInput = findViewById(R.id.editTextInput);
        spinnerMetric = findViewById(R.id.spinnerMetric);
        textViewResult = findViewById(R.id.textViewResult);
        buttonCount = findViewById(R.id.buttonCount);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.metrics_options,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerMetric.setAdapter(adapter);

        buttonCount.setOnClickListener(v -> {
            String input = editTextInput.getText().toString();
            if (input.trim().isEmpty()) {
                Toast.makeText(
                        MainActivity.this,
                        getString(R.string.warning_empty),
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }
            MetricsCalculator.Metric metric =
                    mapSelectionToMetric(spinnerMetric.getSelectedItemPosition());
            int result = MetricsCalculator.count(metric, input);
            textViewResult.setText(getString(R.string.result_format, result));
        });
    }

    private MetricsCalculator.Metric mapSelectionToMetric(int position) {
        switch (position) {
            case 0: return MetricsCalculator.Metric.SENTENCES;
            case 1: return MetricsCalculator.Metric.WORDS;
            case 2: return MetricsCalculator.Metric.CHARS;
            case 3: return MetricsCalculator.Metric.NUMBERS;
            default: return MetricsCalculator.Metric.WORDS;
        }
    }
}
