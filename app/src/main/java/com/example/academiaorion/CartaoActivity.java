
package com.example.academiaorion;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CartaoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cartao);

        EditText edtNome = findViewById(R.id.edtNomeCartao);
        EditText edtNumero = findViewById(R.id.edtNumeroCartao);
        EditText edtValidade = findViewById(R.id.edtValidadeCartao);
        EditText edtCvv = findViewById(R.id.edtCvvCartao);
        Button btnConfirmar = findViewById(R.id.btnConfirmarCartao);

        String plano = getIntent().getStringExtra("planoSelecionado");

        btnConfirmar.setOnClickListener(v -> {

            String nome = edtNome.getText().toString().trim();
            String numero = edtNumero.getText().toString().replaceAll("\\s", "");
            String validade = edtValidade.getText().toString().trim();
            String cvv = edtCvv.getText().toString().trim();

            if (nome.isEmpty() || numero.isEmpty()
                    || validade.isEmpty() || cvv.isEmpty()) {

                Toast.makeText(this,
                        "Preencha todos os campos!",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            if (numero.length() != 16 || cvv.length() != 3) {
                Toast.makeText(this,
                        "Confira os dados fictícios do cartão!",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(this, PagamentoSucessoActivity.class);
            intent.putExtra("planoSelecionado", plano);
            startActivity(intent);
            finish();
        });
    }
}
