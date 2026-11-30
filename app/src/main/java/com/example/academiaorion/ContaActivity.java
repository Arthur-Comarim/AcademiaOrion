
package com.example.academiaorion;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class ContaActivity extends AppCompatActivity {

    private Button btnVoltarConta;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_conta);

        inicializarComponentes();
        configurarBotoes();
    }

    private void inicializarComponentes() {

        btnVoltarConta = findViewById(R.id.btnVoltarConta);
    }

    private void configurarBotoes() {

        btnVoltarConta.setOnClickListener(v -> {
            finish();
        });
    }
}
