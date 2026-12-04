
package com.example.academiaorion;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class PagamentoActivity extends AppCompatActivity {

    TextView txtPlanoSelecionado;
    TextView txtValorPlano;
    RadioGroup rgFormaPagamento;
    Button btnContinuarPagamento;

    String plano;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pagamento);

        txtPlanoSelecionado = findViewById(R.id.txtPlanoSelecionado);
        txtValorPlano = findViewById(R.id.txtValorPlano);
        rgFormaPagamento = findViewById(R.id.rgFormaPagamento);
        btnContinuarPagamento = findViewById(R.id.btnContinuarPagamento);

        plano = getIntent().getStringExtra("planoSelecionado");

        if (plano == null || plano.isEmpty()) {
            plano = "Básico";
        }

        txtPlanoSelecionado.setText("Plano " + plano);

        switch (plano) {
            case "Intermediário":
                txtValorPlano.setText("R$ 59,90 / mês");
                break;

            case "Premium":
                txtValorPlano.setText("R$ 79,90 / mês");
                break;

            default:
                txtValorPlano.setText("R$ 49,90 / mês");
                break;
        }

        btnContinuarPagamento.setOnClickListener(v -> {

            int formaPagamento = rgFormaPagamento.getCheckedRadioButtonId();

            if (formaPagamento == -1) {
                Toast.makeText(this,
                        "Escolha uma forma de pagamento!",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent;

            if (formaPagamento == R.id.rbPix) {
                intent = new Intent(this, PixActivity.class);
            } else {
                intent = new Intent(this, CartaoActivity.class);
            }

            intent.putExtra("planoSelecionado", plano);
            startActivity(intent);
        });
    }
}
