package com.example.task12a;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Ajuste de insets para Edge-to-edge
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Vincular vistas
        Button toastButton = findViewById(R.id.button_toast);
        Button countButton = findViewById(R.id.button_count);
        TextView showCount = findViewById(R.id.show_count);

        // Mostrar Toast al pulsar (expresión lambda)
        toastButton.setOnClickListener(v -> Toast.makeText(MainActivity.this, "Hello Toast", Toast.LENGTH_SHORT).show());

        // Incrementar contador
        countButton.setOnClickListener(v -> {
            String current = showCount.getText().toString();
            int value;
            try {
                value = Integer.parseInt(current);
            } catch (NumberFormatException e) {
                // si no es número, reiniciar a 0
                value = 0;
            }
            value++;
            showCount.setText(String.valueOf(value));
        });
    }
}