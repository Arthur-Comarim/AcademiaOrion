
package com.example.academiaorion;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Switch;

import androidx.appcompat.app.AppCompatActivity;

public class NotificacoesActivity extends AppCompatActivity {

    private Button btnVoltarNotificacoes;

    private Switch switchEmail;
    private Switch switchApp;
    private Switch switchFatura;

    private SharedPreferences preferencias;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notificacoes);

        inicializarComponentes();
        carregarPreferencias();
        configurarBotoes();
        configurarInterruptores();
    }

    private void inicializarComponentes() {

        btnVoltarNotificacoes = findViewById(R.id.btnVoltarNotificacoes);

        switchEmail = findViewById(R.id.switchEmail);
        switchApp = findViewById(R.id.switchApp);
        switchFatura = findViewById(R.id.switchFatura);

        preferencias = getSharedPreferences(
                "preferencias_notificacoes",
                MODE_PRIVATE
        );
    }

    private void carregarPreferencias() {

        switchEmail.setChecked(
                preferencias.getBoolean("email", true)
        );

        switchApp.setChecked(
                preferencias.getBoolean("app", true)
        );

        switchFatura.setChecked(
                preferencias.getBoolean("fatura", true)
        );
    }

    private void configurarBotoes() {

        btnVoltarNotificacoes.setOnClickListener(v -> {
            finish();
        });
    }

    private void configurarInterruptores() {

        switchEmail.setOnCheckedChangeListener((buttonView, marcado) -> {
            preferencias.edit().putBoolean("email", marcado).apply();
        });

        switchApp.setOnCheckedChangeListener((buttonView, marcado) -> {
            preferencias.edit().putBoolean("app", marcado).apply();
        });

        switchFatura.setOnCheckedChangeListener((buttonView, marcado) -> {
            preferencias.edit().putBoolean("fatura", marcado).apply();
        });
    }
}
