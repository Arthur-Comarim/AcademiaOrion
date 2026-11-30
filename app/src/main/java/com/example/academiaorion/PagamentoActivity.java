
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

        // Conectar elementos do XML
        txtPlanoSelecionado = findViewById(R.id.txtPlanoSelecionado);
        txtValorPlano = findViewById(R.id.txtValorPlano);

        rgFormaPagamento = findViewById(R.id.rgFormaPagamento);

        btnContinuarPagamento = findViewById(R.id.btnContinuarPagamento);

        // Receber plano escolhido anteriormente
        plano = getIntent().getStringExtra("planoSelecionado");

        if (plano == null || plano.isEmpty()) {
            plano = "Básico";
        }

        txtPlanoSelecionado.setText("Plano " + plano);

        // Definir valor conforme o plano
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

        // Botão continuar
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
                    "Etapa demonstrativa concluída!",
                    Toast.LENGTH_SHORT
            ).show();

            // Abrir a Home
            Intent intent = new Intent(
                    PagamentoActivity.this,
                    HomeActivity.class
            );

            // Enviar o plano selecionado
            intent.putExtra("planoSelecionado", plano);

            startActivity(intent);

            // Encerrar a tela de pagamento
            finish();
        });
    }
}
