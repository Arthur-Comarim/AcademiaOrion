package com.example.academiaorion;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText edtEmail;
    EditText edtSenha;

    Button btnEntrar;
    TextView txtCriarConta;

    TextView txtEsqueciSenha;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        edtEmail = findViewById(R.id.edtEmailLogin);
        edtSenha = findViewById(R.id.edtSenhaLogin);

        btnEntrar = findViewById(R.id.btnEntrar);
        txtCriarConta = findViewById(R.id.txtCriarConta);
        txtEsqueciSenha = findViewById(R.id.txtEsqueciSenha);

        // Entrar no aplicativo
        btnEntrar.setOnClickListener(v -> {

            String email = edtEmail.getText().toString().trim();
            String senha = edtSenha.getText().toString();

            if (email.isEmpty() || senha.isEmpty()) {

                Toast.makeText(
                        LoginActivity.this,
                        "Preencha todos os campos!",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            Toast.makeText(
                    LoginActivity.this,
                    "Login preenchido!",
                    Toast.LENGTH_SHORT
            ).show();

            Intent intent = new Intent(
                    LoginActivity.this,
                    PlanosActivity.class
            );

            startActivity(intent);
        });

        // Abrir cadastro
        txtCriarConta.setOnClickListener(v -> {

            Intent intent = new Intent(
                    LoginActivity.this,
                    MainActivity.class
            );

            startActivity(intent);
        });

        // Recuperação de senha demonstrativa
        txtEsqueciSenha.setOnClickListener(v -> {

            Toast.makeText(
                    LoginActivity.this,
                    "Recuperação de senha em desenvolvimento.",
                    Toast.LENGTH_SHORT
            ).show();
        });
    }
}