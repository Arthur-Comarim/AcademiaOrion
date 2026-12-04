
package com.example.academiaorion;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class PagamentoSucessoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pagamento_sucesso);

        TextView txtPlanoSucesso = findViewById(R.id.txtPlanoSucesso);
        Button btnIrHome = findViewById(R.id.btnIrHome);

        String planoRecebido = getIntent().getStringExtra("planoSelecionado");

        final String plano = (planoRecebido == null)
                ? "Básico"
                : planoRecebido;

        txtPlanoSucesso.setText("Plano " + plano);

        btnIrHome.setOnClickListener(v -> {

            Intent intent = new Intent(
                    PagamentoSucessoActivity.this,
                    HomeActivity.class
            );

            intent.putExtra("planoSelecionado", plano);

            intent.setFlags(
                    Intent.FLAG_ACTIVITY_CLEAR_TOP |
                            Intent.FLAG_ACTIVITY_NEW_TASK
            );

            startActivity(intent);
            finish();
        });
    }
}
