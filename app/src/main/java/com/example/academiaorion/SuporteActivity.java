
package com.example.academiaorion;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SuporteActivity extends AppCompatActivity {

    private Button btnVoltarSuporte;
    private Button btnEnviarMensagem;
    private EditText edtMensagemSuporte;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_suporte);

        inicializarComponentes();
        configurarBotoes();
    }

    private void inicializarComponentes() {

        btnVoltarSuporte = findViewById(R.id.btnVoltarSuporte);
        btnEnviarMensagem = findViewById(R.id.btnEnviarMensagem);
        edtMensagemSuporte = findViewById(R.id.edtMensagemSuporte);
    }

    private void configurarBotoes() {

        btnVoltarSuporte.setOnClickListener(v -> {
            finish();
        });

        btnEnviarMensagem.setOnClickListener(v -> {

            String mensagem = edtMensagemSuporte.getText()
                    .toString()
                    .trim();

            if (mensagem.isEmpty()) {

                Toast.makeText(
                        this,
                        "Digite uma mensagem antes de enviar.",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            Toast.makeText(
                    this,
                    "Mensagem registrada para demonstração!",
                    Toast.LENGTH_SHORT
            ).show();

            edtMensagemSuporte.setText("");
        });
    }
}
