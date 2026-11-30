
package com.example.academiaorion;

import android.os.Bundle;
import android.app.DatePickerDialog;
import android.widget.EditText;
import android.widget.Button;
import android.widget.Toast;
import android.content.Intent;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    // 1. Declarando os componentes
    EditText edtNome;
    EditText edtCpf;
    EditText edtEmail;
    EditText edtNascimento;
    EditText edtSenha;
    EditText edtConfirmarSenha;

    Button btnCadastrar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_main);

        // 2. Configuração das bordas da tela
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(
                    WindowInsetsCompat.Type.systemBars()
            );

            v.setPadding(
                    systemBars.left,
                    systemBars.top,
                    systemBars.right,
                    systemBars.bottom
            );

            return insets;
        });

        // 3. Conectando Java com XML
        edtNome = findViewById(R.id.edtNome);
        edtCpf = findViewById(R.id.edtCpf);
        edtEmail = findViewById(R.id.edtEmail);
        edtNascimento = findViewById(R.id.edtNascimento);
        edtSenha = findViewById(R.id.edtSenha);
        edtConfirmarSenha = findViewById(R.id.edtConfirmarSenha);

        btnCadastrar = findViewById(R.id.btnCadastrar);

        // 4. Configurando a seleção da data
        edtNascimento.setOnClickListener(v -> {

            Calendar calendario = Calendar.getInstance();

            int ano = calendario.get(Calendar.YEAR);
            int mes = calendario.get(Calendar.MONTH);
            int dia = calendario.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog seletorData = new DatePickerDialog(
                    MainActivity.this,

                    (view, anoSelecionado, mesSelecionado, diaSelecionado) -> {

                        String data = String.format(
                                "%02d/%02d/%04d",
                                diaSelecionado,
                                mesSelecionado + 1,
                                anoSelecionado
                        );

                        edtNascimento.setText(data);
                    },

                    ano, mes, dia
            );

            // Impede selecionar uma data futura
            seletorData.getDatePicker().setMaxDate(
                    System.currentTimeMillis()
            );

            seletorData.show();

        });

        // 5. Configurando o botão cadastrar
        btnCadastrar.setOnClickListener(v -> {

            String nome = edtNome.getText().toString().trim();
            String cpf = edtCpf.getText().toString().trim();
            String email = edtEmail.getText().toString().trim();
            String nascimento = edtNascimento.getText().toString().trim();
            String senha = edtSenha.getText().toString();
            String confirmarSenha = edtConfirmarSenha.getText().toString();

            // Verificando campos vazios
            if (nome.isEmpty() || cpf.isEmpty() ||
                    email.isEmpty() || nascimento.isEmpty() ||
                    senha.isEmpty() || confirmarSenha.isEmpty()) {

                Toast.makeText(
                        MainActivity.this,
                        "Preencha todos os campos!",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            // Verificando quantidade de dígitos do CPF
            String cpfNumeros = cpf.replaceAll("[^0-9]", "");

            if (cpfNumeros.length() != 11) {

                edtCpf.setError("CPF deve possuir 11 dígitos");
                edtCpf.requestFocus();

                return;
            }

            // Verificando formato do email
            if (!android.util.Patterns.EMAIL_ADDRESS
                    .matcher(email).matches()) {

                edtEmail.setError("Digite um email válido");
                edtEmail.requestFocus();

                return;
            }

            // Verificando se as senhas coincidem
            if (!senha.equals(confirmarSenha)) {

                edtConfirmarSenha.setError(
                        "As senhas não coincidem"
                );

                edtConfirmarSenha.requestFocus();

                return;
            }

            // Salvar os dados do cadastro no dispositivo
            android.content.SharedPreferences preferencias =
                    getSharedPreferences("dados_usuario", MODE_PRIVATE);

            preferencias.edit()
                    .putString("nome", nome)
                    .putString("cpf", cpfNumeros)
                    .putString("email", email)
                    .putString("senha", senha)
                    .apply();

            // Cadastro validado
            Toast.makeText(
                    MainActivity.this,
                    "Cadastro validado com sucesso!",
                    Toast.LENGTH_SHORT
            ).show();

            // Ir para a seleção de planos
            Intent intent = new Intent(
                    MainActivity.this,
                    PlanosActivity.class
            );

            startActivity(intent);

        });

    }
}
