
package com.example.academiaorion;

import android.os.Bundle;
import android.content.Intent;
import android.content.SharedPreferences;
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

            // Recuperar os dados cadastrados
            SharedPreferences preferencias =
                    getSharedPreferences("dados_usuario", MODE_PRIVATE);

            String emailSalvo = preferencias.getString("email", "");
            String senhaSalva = preferencias.getString("senha", "");

            // Comparar os dados digitados
            if (email.equalsIgnoreCase(emailSalvo)
                    && senha.equals(senhaSalva)
                    && !emailSalvo.isEmpty()) {

                Toast.makeText(
                        LoginActivity.this,
                        "Login realizado com sucesso!",
                        Toast.LENGTH_SHORT
                ).show();

                Intent intent = new Intent(
                        LoginActivity.this,
                        HomeActivity.class
                );

                intent.setFlags(
                        Intent.FLAG_ACTIVITY_NEW_TASK |
                                Intent.FLAG_ACTIVITY_CLEAR_TASK
                );

                startActivity(intent);

            } else {

                Toast.makeText(
                        LoginActivity.this,
                        "E-mail ou senha incorretos!",
                        Toast.LENGTH_SHORT
                ).show();

            }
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

            Intent intent = new Intent(
                    LoginActivity.this,
                    RecuperarSenhaActivity.class
            );
            startActivity(intent);
        });
    }
}
