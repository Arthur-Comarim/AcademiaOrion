
package com.example.academiaorion;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class PrivacidadeActivity extends AppCompatActivity {

    private Button btnVoltarPrivacidade;
    private Button btnRedefinirSenha;

    private Switch switchVerificacao;

    private SharedPreferences preferencias;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_privacidade);

        inicializarComponentes();
        carregarPreferencias();
        configurarBotoes();
        configurarVerificacao();
    }

    private void inicializarComponentes() {

        btnVoltarPrivacidade = findViewById(R.id.btnVoltarPrivacidade);
        btnRedefinirSenha = findViewById(R.id.btnRedefinirSenha);

        switchVerificacao = findViewById(R.id.switchVerificacao);

        preferencias = getSharedPreferences(
                "preferencias_privacidade",
                MODE_PRIVATE
        );
    }

    private void carregarPreferencias() {

        boolean ativada = preferencias.getBoolean(
                "verificacao_dois_fatores",
                false
        );

        switchVerificacao.setChecked(ativada);
    }

    private void configurarBotoes() {

        btnVoltarPrivacidade.setOnClickListener(v -> {
            finish();
        });

        btnRedefinirSenha.setOnClickListener(v -> {

            Toast.makeText(
                    this,
                    "Recuperação de senha em desenvolvimento.",
                    Toast.LENGTH_SHORT
            ).show();

        });
    }

    private void configurarVerificacao() {

        switchVerificacao.setOnCheckedChangeListener(
                (buttonView, marcado) -> {

                    preferencias.edit()
                            .putBoolean("verificacao_dois_fatores", marcado)
                            .apply();

                    String mensagem = marcado
                            ? "Preferência ativada."
                            : "Preferência desativada.";

                    Toast.makeText(
                            this,
                            mensagem,
                            Toast.LENGTH_SHORT
                    ).show();
                }
        );
    }
}
