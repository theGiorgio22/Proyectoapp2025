package com.example.trabajogrupal01;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;

public class LoginActivity extends AppCompatActivity {
    //declarar una variable
    TextView tvIrClave;
    TextView tvRegistro;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        tvIrClave = findViewById(R.id.sonsoLogin);

        tvIrClave.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, VerificacionActivity.class);
            startActivity(intent);
        });

        tvRegistro = findViewById(R.id.Link1);

        tvRegistro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });
    }
}