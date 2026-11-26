
package com.example.academiaorion;

import android.os.Bundle;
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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pagamento);

        txtPlanoSelecionado = findViewById(R.id.txtPlanoSelecionado);
        txtValorPlano = findViewById(R.id.txtValorPlano);

        rgFormaPagamento = findViewById(R.id.rgFormaPagamento);

        btnContinuarPagamento = findViewById(R.id.btnContinuarPagamento);

        // Recebe o plano escolhido anteriormente
        String plano = getIntent().getStringExtra("planoSelecionado");

        if (plano == null) {
            plano = "Básico";
        }

        txtPlanoSelecionado.setText("Plano " + plano);

        // Define o valor conforme o plano
        switch (plano) {

            case "Intermediário":
                txtValorPlano.setText("R$ 99,90 / mês");
                break;

            case "Premium":
                txtValorPlano.setText("R$ 129,90 / mês");
                break;

            default:
                txtValorPlano.setText("R$ 79,90 / mês");
                break;
        }

        btnContinuarPagamento.setOnClickListener(v -> {

            int formaPagamento =
                    rgFormaPagamento.getCheckedRadioButtonId();

            if (formaPagamento == -1) {

                Toast.makeText(
                        PagamentoActivity.this,
                        "Escolha uma forma de pagamento!",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            Toast.makeText(
                    PagamentoActivity.this,
                    "Forma de pagamento selecionada!",
                    Toast.LENGTH_SHORT
            ).show();

        });
    }
}
