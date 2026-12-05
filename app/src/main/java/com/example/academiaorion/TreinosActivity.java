package com.example.academiaorion;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class TreinosActivity extends AppCompatActivity {

    private LinearLayout layoutInicio, layoutSetores, layoutChecklist;
    private LinearLayout listaSetores, listaExercicios;

    private Button btnComecar, btnMontarTreino, btnFinalizar;
    private Button btnVoltarHome, btnVoltarSetores;

    private TextView txtTituloChecklist;

    private final ArrayList<CheckBox> exerciciosMarcados = new ArrayList<>();
    private final ArrayList<String> nomesExercicios = new ArrayList<>();
    private final ArrayList<String> seriesExercicios = new ArrayList<>();
    private final ArrayList<String> repeticoesExercicios = new ArrayList<>();

    // Setor, exercício, séries e repetições
    private final String[][][] dadosTreino = {
            {
                    {"Peito", "Supino com halteres", "3", "12"},
                    {"Peito", "Crucifixo", "3", "12"},
                    {"Peito", "Flexão de braços", "3", "12"}
            },
            {
                    {"Costas", "Puxada frontal", "3", "12"},
                    {"Costas", "Remada baixa", "3", "12"},
                    {"Costas", "Remada com halteres", "3", "12"}
            },
            {
                    {"Ombros", "Elevação lateral", "3", "12"},
                    {"Ombros", "Desenvolvimento", "3", "12"},
                    {"Ombros", "Elevação frontal", "3", "12"}
            },
            {
                    {"Bíceps", "Rosca direta", "3", "12"},
                    {"Bíceps", "Rosca alternada", "3", "12"},
                    {"Bíceps", "Rosca martelo", "3", "12"}
            },
            {
                    {"Tríceps", "Tríceps na polia", "3", "12"},
                    {"Tríceps", "Tríceps francês", "3", "12"},
                    {"Tríceps", "Extensão de tríceps", "3", "12"}
            },
            {
                    {"Pernas", "Agachamento", "3", "12"},
                    {"Pernas", "Leg press", "3", "12"},
                    {"Pernas", "Cadeira extensora", "3", "12"},
                    {"Pernas", "Mesa flexora", "3", "12"}
            },
            {
                    {"Abdômen", "Abdominal tradicional", "3", "15"},
                    {"Abdômen", "Prancha", "3", "30 segundos"},
                    {"Abdômen", "Abdominal bicicleta", "3", "15"}
            }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_treinos);

        layoutInicio = findViewById(R.id.layoutInicio);
        layoutSetores = findViewById(R.id.layoutSetores);
        layoutChecklist = findViewById(R.id.layoutChecklist);

        listaSetores = findViewById(R.id.listaSetores);
        listaExercicios = findViewById(R.id.listaExercicios);

        btnComecar = findViewById(R.id.btnComecar);
        btnMontarTreino = findViewById(R.id.btnMontarTreino);
        btnFinalizar = findViewById(R.id.btnFinalizar);
        btnVoltarHome = findViewById(R.id.btnVoltarHome);
        btnVoltarSetores = findViewById(R.id.btnVoltarSetores);

        txtTituloChecklist = findViewById(R.id.txtTituloChecklist);

        btnComecar.setOnClickListener(v -> {
            layoutInicio.setVisibility(View.GONE);
            layoutSetores.setVisibility(View.VISIBLE);
        });

        btnMontarTreino.setOnClickListener(v -> montarTreino());

        btnFinalizar.setOnClickListener(v -> finalizarTreino());

        btnVoltarSetores.setOnClickListener(v -> {
            layoutChecklist.setVisibility(View.GONE);
            layoutSetores.setVisibility(View.VISIBLE);
        });

        btnVoltarHome.setOnClickListener(v -> finish());

        criarOpcoesDeSetores();
    }

    private void criarOpcoesDeSetores() {
        listaSetores.removeAllViews();

        String[] setores = {
                "Peito", "Costas", "Ombros", "Bíceps",
                "Tríceps", "Pernas", "Abdômen"
        };

        for (String setor : setores) {
            CheckBox checkBox = new CheckBox(this);
            checkBox.setText(setor);
            checkBox.setTextSize(17);
            checkBox.setTextColor(0xFF222222);
            checkBox.setPadding(8, 12, 8, 12);
            listaSetores.addView(checkBox);
        }
    }

    private void montarTreino() {
        ArrayList<String> setoresSelecionados = new ArrayList<>();

        for (int i = 0; i < listaSetores.getChildCount(); i++) {
            CheckBox checkBox = (CheckBox) listaSetores.getChildAt(i);

            if (checkBox.isChecked()) {
                setoresSelecionados.add(checkBox.getText().toString());
            }
        }

        if (setoresSelecionados.isEmpty()) {
            Toast.makeText(this, "Selecione pelo menos um setor.",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        listaExercicios.removeAllViews();
        exerciciosMarcados.clear();
        nomesExercicios.clear();
        seriesExercicios.clear();
        repeticoesExercicios.clear();

        for (String[][] setor : dadosTreino) {
            String nomeSetor = setor[0][0];

            if (setoresSelecionados.contains(nomeSetor)) {
                TextView titulo = new TextView(this);
                titulo.setText(nomeSetor);
                titulo.setTextSize(19);
                titulo.setTextColor(0xFF222222);
                titulo.setTypeface(null, android.graphics.Typeface.BOLD);
                titulo.setPadding(0, 16, 0, 6);
                listaExercicios.addView(titulo);

                for (String[] dados : setor) {
                    String nome = dados[1];
                    String series = dados[2];
                    String repeticoes = dados[3];

                    LinearLayout item = new LinearLayout(this);
                    item.setOrientation(LinearLayout.VERTICAL);
                    item.setPadding(8, 8, 8, 12);

                    CheckBox exercicio = new CheckBox(this);
                    exercicio.setText(nome);
                    exercicio.setTextSize(16);
                    exercicio.setTextColor(0xFF333333);

                    TextView detalhes = new TextView(this);
                    detalhes.setText("Séries: " + series
                            + "  |  Repetições: " + repeticoes);
                    detalhes.setTextSize(13);
                    detalhes.setTextColor(0xFF666666);
                    detalhes.setPadding(36, 0, 0, 4);

                    item.addView(exercicio);
                    item.addView(detalhes);
                    listaExercicios.addView(item);

                    exerciciosMarcados.add(exercicio);
                    nomesExercicios.add(nome);
                    seriesExercicios.add(series);
                    repeticoesExercicios.add(repeticoes);

                    exercicio.setOnCheckedChangeListener((button, checked) ->
                            atualizarBotaoFinalizar());
                }
            }
        }

        txtTituloChecklist.setText("Checklist do treino");
        layoutSetores.setVisibility(View.GONE);
        layoutChecklist.setVisibility(View.VISIBLE);

        atualizarBotaoFinalizar();
    }

    private void atualizarBotaoFinalizar() {
        boolean todosMarcados = !exerciciosMarcados.isEmpty();

        for (CheckBox exercicio : exerciciosMarcados) {
            if (!exercicio.isChecked()) {
                todosMarcados = false;
                break;
            }
        }

        btnFinalizar.setEnabled(todosMarcados);
        btnFinalizar.setAlpha(todosMarcados ? 1f : 0.5f);
    }

    private void finalizarTreino() {
        SharedPreferences preferencias =
                getSharedPreferences("historico_treinos", MODE_PRIVATE);

        try {
            String salvo = preferencias.getString("lista", "[]");
            JSONArray historico = new JSONArray(salvo);

            JSONObject treino = new JSONObject();

            String data = new SimpleDateFormat(
                    "dd/MM/yyyy HH:mm", new Locale("pt", "BR")
            ).format(new Date());

            treino.put("data", data);

            JSONArray setores = new JSONArray();

            for (int i = 0; i < listaSetores.getChildCount(); i++) {
                CheckBox setor = (CheckBox) listaSetores.getChildAt(i);

                if (setor.isChecked()) {
                    setores.put(setor.getText().toString());
                }
            }

            JSONArray exercicios = new JSONArray();

            for (int i = 0; i < exerciciosMarcados.size(); i++) {
                JSONObject exercicio = new JSONObject();

                exercicio.put("nome", nomesExercicios.get(i));
                exercicio.put("series", seriesExercicios.get(i));
                exercicio.put("repeticoes", repeticoesExercicios.get(i));

                exercicios.put(exercicio);
            }

            treino.put("setores", setores);
            treino.put("exercicios", exercicios);

            historico.put(treino);

            preferencias.edit()
                    .putString("lista", historico.toString())
                    .apply();

            Toast.makeText(this, "Treino salvo no histórico!",
                    Toast.LENGTH_LONG).show();

            finish();

        } catch (Exception e) {
            Toast.makeText(this, "Não foi possível salvar o treino.",
                    Toast.LENGTH_SHORT).show();
        }
    }
}