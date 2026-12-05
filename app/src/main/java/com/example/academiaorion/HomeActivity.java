package com.example.academiaorion;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONObject;

public class HomeActivity extends AppCompatActivity {

    TextView txtNomePlanoHome, txtStatusPlano, txtBoasVindas;

    TextView btnInicio, btnMeusTreinos, btnMenu;

    FrameLayout fundoMenu;

    TextView btnFecharMenu, btnAulas, btnConfiguracoes;
    TextView btnAcessibilidade, btnPagamentos, btnSair;

    ScrollView scrollHome;
    LinearLayout listaHistoricoTreinos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        inicializarComponentes();
        carregarPlano();
        carregarNomeUsuario();
        carregarHistorico();
        configurarNavegacao();
    }

    private void inicializarComponentes() {
        txtNomePlanoHome = findViewById(R.id.txtNomePlanoHome);
        txtStatusPlano = findViewById(R.id.txtStatusPlano);
        txtBoasVindas = findViewById(R.id.txtBoasVindas);

        listaHistoricoTreinos = findViewById(R.id.listaHistoricoTreinos);

        btnInicio = findViewById(R.id.btnInicio);
        btnMeusTreinos = findViewById(R.id.btnMeusTreinos);
        btnMenu = findViewById(R.id.btnMenu);

        fundoMenu = findViewById(R.id.fundoMenu);

        btnFecharMenu = findViewById(R.id.btnFecharMenu);
        btnAulas = findViewById(R.id.btnAulas);
        btnConfiguracoes = findViewById(R.id.btnConfiguracoes);
        btnAcessibilidade = findViewById(R.id.btnAcessibilidade);
        btnPagamentos = findViewById(R.id.btnPagamentos);
        btnSair = findViewById(R.id.btnSair);

        scrollHome = findViewById(R.id.scrollHome);
    }

    private void carregarPlano() {
        String plano = getIntent().getStringExtra("planoSelecionado");

        if (plano == null || plano.isEmpty()) {
            plano = getSharedPreferences("dados_usuario", MODE_PRIVATE)
                    .getString("planoSelecionado", "Básico");
        }

        txtNomePlanoHome.setText("Seu plano: " + plano);
        txtStatusPlano.setText("Plano selecionado");
    }

    private void carregarNomeUsuario() {
        SharedPreferences preferencias =
                getSharedPreferences("dados_usuario", MODE_PRIVATE);

        String nomeCompleto = preferencias.getString("nome", "Usuário").trim();

        String primeiroNome = nomeCompleto.isEmpty()
                ? "Usuário"
                : nomeCompleto.split("\\s+")[0];

        txtBoasVindas.setText("Olá, " + primeiroNome + "! Tenha um bom treino.");
    }

    private void carregarHistorico() {
        listaHistoricoTreinos.removeAllViews();

        SharedPreferences preferencias =
                getSharedPreferences("historico_treinos", MODE_PRIVATE);

        String salvo = preferencias.getString("lista", "[]");

        try {
            JSONArray historico = new JSONArray(salvo);

            if (historico.length() == 0) {
                TextView vazio = new TextView(this);
                vazio.setText("Você ainda não concluiu nenhum treino.");
                vazio.setTextColor(Color.DKGRAY);
                vazio.setTextSize(14);
                vazio.setPadding(12, 12, 12, 12);
                listaHistoricoTreinos.addView(vazio);
                return;
            }

            for (int i = historico.length() - 1; i >= 0; i--) {
                JSONObject treino = historico.getJSONObject(i);

                String data = treino.optString("data", "");
                JSONArray setores = treino.optJSONArray("setores");
                JSONArray exercicios = treino.optJSONArray("exercicios");

                LinearLayout card = new LinearLayout(this);
                card.setOrientation(LinearLayout.VERTICAL);
                card.setPadding(16, 14, 16, 14);

                GradientDrawable fundo = new GradientDrawable();
                fundo.setColor(Color.WHITE);
                fundo.setCornerRadius(18);
                card.setBackground(fundo);
                card.setElevation(3);

                LinearLayout.LayoutParams parametros =
                        new LinearLayout.LayoutParams(
                                LinearLayout.LayoutParams.MATCH_PARENT,
                                LinearLayout.LayoutParams.WRAP_CONTENT
                        );

                parametros.setMargins(0, 0, 0, 14);
                card.setLayoutParams(parametros);

                TextView titulo = new TextView(this);
                titulo.setText("Treino concluído");
                titulo.setTextColor(Color.BLACK);
                titulo.setTextSize(16);
                titulo.setTypeface(null, Typeface.BOLD);

                TextView dataTexto = new TextView(this);
                dataTexto.setText(data);
                dataTexto.setTextColor(0xFF666666);
                dataTexto.setTextSize(13);
                dataTexto.setPadding(0, 5, 0, 8);

                TextView areas = new TextView(this);
                areas.setText("Áreas: " + montarLista(setores));
                areas.setTextColor(0xFF444444);
                areas.setTextSize(14);

                TextView quantidade = new TextView(this);
                quantidade.setText("Exercícios concluídos: "
                        + (exercicios != null ? exercicios.length() : 0));
                quantidade.setTextColor(0xFF444444);
                quantidade.setTextSize(14);
                quantidade.setPadding(0, 5, 0, 0);

                card.addView(titulo);
                card.addView(dataTexto);
                card.addView(areas);
                card.addView(quantidade);

                // Mostra também os exercícios e suas séries/repetições.
                if (exercicios != null) {
                    for (int j = 0; j < exercicios.length(); j++) {
                        Object item = exercicios.get(j);

                        String descricao;

                        if (item instanceof JSONObject) {
                            JSONObject exercicio = (JSONObject) item;

                            descricao = "• " + exercicio.optString("nome")
                                    + " — " + exercicio.optString("series")
                                    + " séries de "
                                    + exercicio.optString("repeticoes");
                        } else {
                            // Compatibilidade com históricos antigos.
                            descricao = "• " + String.valueOf(item);
                        }

                        TextView detalheExercicio = new TextView(this);
                        detalheExercicio.setText(descricao);
                        detalheExercicio.setTextColor(0xFF666666);
                        detalheExercicio.setTextSize(13);
                        detalheExercicio.setPadding(0, 7, 0, 0);

                        card.addView(detalheExercicio);
                    }
                }

                listaHistoricoTreinos.addView(card);
            }

        } catch (Exception e) {
            TextView erro = new TextView(this);
            erro.setText("Não foi possível carregar o histórico.");
            erro.setTextColor(Color.DKGRAY);
            listaHistoricoTreinos.addView(erro);
        }
    }

    private String montarLista(JSONArray lista) {
        if (lista == null || lista.length() == 0) {
            return "Não informado";
        }

        StringBuilder texto = new StringBuilder();

        for (int i = 0; i < lista.length(); i++) {
            if (i > 0) {
                texto.append(", ");
            }

            texto.append(lista.optString(i));
        }

        return texto.toString();
    }

    private void configurarNavegacao() {
        btnInicio.setOnClickListener(v -> {
            scrollHome.smoothScrollTo(0, 0);
            fecharMenu();
        });

        btnMeusTreinos.setOnClickListener(v -> abrirTreinos());

        btnMenu.setOnClickListener(v -> abrirMenu());

        btnFecharMenu.setOnClickListener(v -> fecharMenu());

        fundoMenu.setOnClickListener(v -> fecharMenu());

        btnAulas.setOnClickListener(v -> {
            fecharMenu();
            startActivity(new Intent(this, AulasActivity.class));
        });

        btnConfiguracoes.setOnClickListener(v -> {
            fecharMenu();
            startActivity(new Intent(this, ConfiguracoesActivity.class));
        });

        btnAcessibilidade.setOnClickListener(v -> {
            fecharMenu();
            startActivity(new Intent(this, AcessibilidadeActivity.class));
        });

        btnPagamentos.setOnClickListener(v -> {
            fecharMenu();
            startActivity(new Intent(this, HistPagActivity.class));
        });

        btnSair.setOnClickListener(v -> {
            Intent intent = new Intent(this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK |
                    Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });
    }

    private void abrirMenu() {
        fundoMenu.setVisibility(View.VISIBLE);
    }

    private void fecharMenu() {
        fundoMenu.setVisibility(View.GONE);
    }

    private void abrirTreinos() {
        startActivity(new Intent(this, TreinosActivity.class));
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (listaHistoricoTreinos != null) {
            carregarHistorico();
        }
    }
}