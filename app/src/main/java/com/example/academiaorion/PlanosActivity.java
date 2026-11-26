
package com.example.academiaorion;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;

public class PlanosActivity extends AppCompatActivity {

    Button btnPlanoBasico;
    Button btnPlanoIntermediario;
    Button btnPlanoPremium;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_planos);

        btnPlanoBasico = findViewById(R.id.btnPlanoBasico);
        btnPlanoIntermediario = findViewById(R.id.btnPlanoIntermediario);
        btnPlanoPremium = findViewById(R.id.btnPlanoPremium);

        btnPlanoBasico.setOnClickListener(v -> {
            selecionarPlano("Básico");
        });

        btnPlanoIntermediario.setOnClickListener(v -> {
            selecionarPlano("Intermediário");
        });

        btnPlanoPremium.setOnClickListener(v -> {
            selecionarPlano("Premium");
        });
    }

    private void selecionarPlano(String plano) {

        Intent intent = new Intent(
                PlanosActivity.this,
                SaudeActivity.class
        );

        intent.putExtra("planoSelecionado", plano);

        startActivity(intent);
    }
}
