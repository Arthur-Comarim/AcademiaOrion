
package com.example.academiaorion;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AcessibilidadeActivity extends AppCompatActivity {

    private Button btnVoltarAcessibilidade;
    private Button btnAplicarAcessibilidade;

    private Switch switchAltoContraste;
    private Switch switchModoEscuro;
    private Switch switchRealceLinks;
    private Switch switchLeitorTela;

    private SeekBar seekFonte;

    private SharedPreferences preferencias;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_acessibilidade);

        inicializarComponentes();
        carregarPreferencias();
        configurarBotoes();
    }

    private void inicializarComponentes() {

        btnVoltarAcessibilidade = findViewById(R.id.btnVoltarAcessibilidade);
        btnAplicarAcessibilidade = findViewById(R.id.btnAplicarAcessibilidade);

        switchAltoContraste = findViewById(R.id.switchAltoContraste);
        switchModoEscuro = findViewById(R.id.switchModoEscuro);
        switchRealceLinks = findViewById(R.id.switchRealceLinks);
        switchLeitorTela = findViewById(R.id.switchLeitorTela);

        seekFonte = findViewById(R.id.seekFonte);

        preferencias = getSharedPreferences(
                "preferencias_acessibilidade",
                MODE_PRIVATE
        );
    }

    private void carregarPreferencias() {

        switchAltoContraste.setChecked(
                preferencias.getBoolean("alto_contraste", false)
        );

        switchModoEscuro.setChecked(
                preferencias.getBoolean("modo_escuro", false)
        );

        switchRealceLinks.setChecked(
                preferencias.getBoolean("realce_links", false)
        );

        switchLeitorTela.setChecked(
                preferencias.getBoolean("leitor_tela", false)
        );

        seekFonte.setProgress(
                preferencias.getInt("tamanho_fonte", 2)
        );
    }

    private void configurarBotoes() {

        btnVoltarAcessibilidade.setOnClickListener(v -> {
            finish();
        });

        btnAplicarAcessibilidade.setOnClickListener(v -> {

            preferencias.edit()
                    .putBoolean("alto_contraste", switchAltoContraste.isChecked())
                    .putBoolean("modo_escuro", switchModoEscuro.isChecked())
                    .putBoolean("realce_links", switchRealceLinks.isChecked())
                    .putBoolean("leitor_tela", switchLeitorTela.isChecked())
                    .putInt("tamanho_fonte", seekFonte.getProgress())
                    .apply();

            Toast.makeText(
                    this,
                    "Preferências de acessibilidade salvas!",
                    Toast.LENGTH_SHORT
            ).show();
        });
    }
}
