
package com.example.academiaorion;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class PagamentosActivity extends AppCompatActivity {

    private Button btnVoltarPagamentos;
    private TextView txtPlanoPagamento;
    private TextView txtStatusPagamento;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pagamentos);

        // Identificando os componentes
        btnVoltarPagamentos = findViewById(R.id.btnVoltarPagamentos);
        txtPlanoPagamento = findViewById(R.id.txtPlanoPagamento);
        txtStatusPagamento = findViewById(R.id.txtStatusPagamento);

        // Recuperando o plano, caso tenha sido enviado por outra tela
        String plano = getIntent().getStringExtra("planoSelecionado");

        if (plano != null && !plano.isEmpty()) {
            txtPlanoPagamento.setText(plano);
        } else {
            txtPlanoPagamento.setText("Plano não informado");
        }

        // Botão para voltar
        btnVoltarPagamentos.setOnClickListener(v -> {
            finish();
        });
    }
}
