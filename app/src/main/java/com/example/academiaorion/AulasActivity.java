
package com.example.academiaorion;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AulasActivity extends AppCompatActivity {

    private Button btnVoltarAulas;

    private TextView txtJiuJitsu;
    private TextView txtBoxe;
    private TextView txtCapoeira;
    private TextView txtPilates;
    private TextView txtGinastica;
    private TextView txtMusculacao;
    private TextView txtYoga;
    private TextView txtSpinning;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_aulas);

        inicializarComponentes();
        configurarBotoes();
    }

    private void inicializarComponentes() {

        btnVoltarAulas = findViewById(R.id.btnVoltarAulas);

        txtJiuJitsu = findViewById(R.id.txtJiuJitsu);
        txtBoxe = findViewById(R.id.txtBoxe);
        txtCapoeira = findViewById(R.id.txtCapoeira);
        txtPilates = findViewById(R.id.txtPilates);
        txtGinastica = findViewById(R.id.txtGinastica);
        txtMusculacao = findViewById(R.id.txtMusculacao);
        txtYoga = findViewById(R.id.txtYoga);
        txtSpinning = findViewById(R.id.txtSpinning);
    }

    private void configurarBotoes() {

        btnVoltarAulas.setOnClickListener(v -> {
            finish();
        });

        configurarCliqueAula(txtJiuJitsu, "Jiu-Jitsu");
        configurarCliqueAula(txtBoxe, "Boxe");
        configurarCliqueAula(txtCapoeira, "Capoeira");
        configurarCliqueAula(txtPilates, "Pilates");
        configurarCliqueAula(txtGinastica, "Ginástica");
        configurarCliqueAula(txtMusculacao, "Musculação");
        configurarCliqueAula(txtYoga, "Yoga");
        configurarCliqueAula(txtSpinning, "Spinning");
    }

    private void configurarCliqueAula(TextView aula, String nome) {

        aula.setOnClickListener(v -> {

            Toast.makeText(
                    this,
                    nome + " selecionado!",
                    Toast.LENGTH_SHORT
            ).show();

        });
    }
}
