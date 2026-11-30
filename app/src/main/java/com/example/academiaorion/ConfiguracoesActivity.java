
package com.example.academiaorion;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ConfiguracoesActivity extends AppCompatActivity {

    private Button btnVoltarConfiguracoes;
    private Button btnNotificacoes;
    private Button btnPrivacidade;
    private Button btnConta;
    private Button btnSuporte;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_configuracoes);

        inicializarComponentes();
        configurarBotoes();
    }

    private void inicializarComponentes() {

        btnVoltarConfiguracoes = findViewById(R.id.btnVoltarConfiguracoes);
        btnNotificacoes = findViewById(R.id.btnNotificacoes);
        btnPrivacidade = findViewById(R.id.btnPrivacidade);
        btnConta = findViewById(R.id.btnConta);
        btnSuporte = findViewById(R.id.btnSuporte);
    }

    private void configurarBotoes() {

        btnVoltarConfiguracoes.setOnClickListener(v -> {
            finish();
        });

        btnNotificacoes.setOnClickListener(v -> {

            Intent intent = new Intent(
                    ConfiguracoesActivity.this,
                    NotificacoesActivity.class
            );

            startActivity(intent);
        });

        btnPrivacidade.setOnClickListener(v -> {

            Intent intent = new Intent(
                    ConfiguracoesActivity.this,
                    PrivacidadeActivity.class
            );

            startActivity(intent);
        });

        btnConta.setOnClickListener(v -> {

            Intent intent = new Intent(
                    ConfiguracoesActivity.this,
                    ContaActivity.class
            );

            startActivity(intent);
        });

        btnSuporte.setOnClickListener(v -> {

            Intent intent = new Intent(
                    ConfiguracoesActivity.this,
                    SuporteActivity.class
            );

            startActivity(intent);
        });
    }

    private void mostrarMensagem(String mensagem) {
        Toast.makeText(this, mensagem, Toast.LENGTH_SHORT).show();
    }
}
