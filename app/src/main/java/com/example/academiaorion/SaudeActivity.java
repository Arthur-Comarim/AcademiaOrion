
package com.example.academiaorion;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;

public class SaudeActivity extends AppCompatActivity {

    RadioGroup rgAtividadeFisica;
    RadioGroup rgRestricoes;
    RadioGroup rgExperiencia;

    EditText edtDescricaoRestricoes;

    Button btnContinuarSaude;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_saude);

        rgAtividadeFisica = findViewById(R.id.rgAtividadeFisica);
        rgRestricoes = findViewById(R.id.rgRestricoes);
        rgExperiencia = findViewById(R.id.rgExperiencia);

        edtDescricaoRestricoes = findViewById(R.id.edtDescricaoRestricoes);

        btnContinuarSaude = findViewById(R.id.btnContinuarSaude);

        btnContinuarSaude.setOnClickListener(v -> {

            // Verifica as respostas selecionadas
            int atividade = rgAtividadeFisica.getCheckedRadioButtonId();
            int restricoes = rgRestricoes.getCheckedRadioButtonId();
            int experiencia = rgExperiencia.getCheckedRadioButtonId();

            // Verifica se alguma pergunta ficou sem resposta
            if (atividade == -1 || restricoes == -1 || experiencia == -1) {

                Toast.makeText(
                        SaudeActivity.this,
                        "Responda todas as perguntas!",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            // Pega o texto da descrição das restrições
            String descricao = edtDescricaoRestricoes
                    .getText().toString().trim();

            // Mostra mensagem de sucesso
            Toast.makeText(
                    SaudeActivity.this,
                    "Questionário preenchido!",
                    Toast.LENGTH_SHORT
            ).show();

            // Abre a próxima tela
            String plano = getIntent().getStringExtra("planoSelecionado");

            Intent intent = new Intent(
                    SaudeActivity.this,
                    PagamentoActivity.class
            );

            intent.putExtra("planoSelecionado", plano);

            startActivity(intent);

        });
        
    }
}
