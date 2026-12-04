
package com.example.academiaorion;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;


import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    // Elementos da tela
    TextView txtNomePlanoHome;
    TextView txtStatusPlano;

    // Botão para acessar exercícios pelo cronograma


    // Navegação inferior
    TextView btnInicio;
    TextView btnMeusTreinos;
    TextView btnMenu;

    // Menu lateral
    FrameLayout fundoMenu;
    TextView btnFecharMenu;
    TextView btnAulas;
    TextView btnConfiguracoes;
    TextView btnAcessibilidade;
    TextView btnPagamentos;
    TextView btnSair;

    ScrollView scrollHome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);


        inicializarComponentes();


        carregarPlano();


        configurarNavegacao();


        configurarGrafico();

        TextView txtBoasVindas = findViewById(R.id.txtBoasVindas);

        SharedPreferences preferencias = getSharedPreferences("dados_usuario", MODE_PRIVATE);

        String nomeCompleto = preferencias.getString("nome", "Usuário");

        String primeiroNome = nomeCompleto.trim().split("\\s+")[0];

        txtBoasVindas.setText("Olá, " + primeiroNome + "!");
    }

    private void inicializarComponentes() {

        txtNomePlanoHome = findViewById(R.id.txtNomePlanoHome);
        txtStatusPlano = findViewById(R.id.txtStatusPlano);

        // Botão do cronograma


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
            plano = "Básico";
        }

        txtNomePlanoHome.setText("Plano: " + plano);

        // Ainda é um status demonstrativo.
        // O status real deverá vir do sistema de pagamentos.
        txtStatusPlano.setText("Aguardando confirmação");
    }

    private void configurarNavegacao() {

        // Botão Início: volta ao topo da página
        btnInicio.setOnClickListener(v -> {
            scrollHome.smoothScrollTo(0, 0);
            fecharMenu();
        });

        // Botão Treinos da barra inferior
        btnMeusTreinos.setOnClickListener(v -> {
            abrirTreinos();
        });


        // Abrir menu lateral
        btnMenu.setOnClickListener(v -> {
            abrirMenu();
        });

        // Fechar menu pelo botão inferior
        btnFecharMenu.setOnClickListener(v -> {
            fecharMenu();
        });

        // Fechar menu tocando na área escura
        fundoMenu.setOnClickListener(v -> {
            fecharMenu();
        });

        // Aulas abre a tela de treinos
        btnAulas.setOnClickListener(v -> {

            fecharMenu();

            Intent intent = new Intent(
                    HomeActivity.this,
                    AulasActivity.class
            );

            startActivity(intent);
        });

        // Opções que ainda serão implementadas
        btnConfiguracoes.setOnClickListener(v -> {
            fecharMenu();

            Intent intent = new Intent(
                    HomeActivity.this,
                    ConfiguracoesActivity.class
            );

            startActivity(intent);
        });

        btnAcessibilidade.setOnClickListener(v -> {

            fecharMenu();

            Intent intent = new Intent(
                    HomeActivity.this,
                    AcessibilidadeActivity.class
            );

            startActivity(intent);
        });

        btnPagamentos.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, HistPagActivity.class);
            startActivity(intent);
        });

        // Sair retorna para a tela de login
        btnSair.setOnClickListener(v -> {
            Intent intent = new Intent(
                    HomeActivity.this,
                    LoginActivity.class
            );

            intent.setFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK |
                            Intent.FLAG_ACTIVITY_CLEAR_TASK
            );

            startActivity(intent);
        });
    }

    private void abrirMenu() {
        fundoMenu.setVisibility(View.VISIBLE);
    }

    private void fecharMenu() {
        fundoMenu.setVisibility(View.GONE);
    }

    // Método que abre a tela de exercícios
    private void abrirTreinos() {

        Intent intent = new Intent(
                HomeActivity.this,
                TreinosActivity.class
        );

        startActivity(intent);
    }

    private void mostrarMensagem(String mensagem) {
        Toast.makeText(
                HomeActivity.this,
                mensagem,
                Toast.LENGTH_SHORT
        ).show();
    }

    private void configurarGrafico() {

        FrameLayout cardEmpenho = findViewById(R.id.cardEmpenho);

        // Remove o espaço reservado no XML
        cardEmpenho.removeAllViews();

        // Adiciona o gráfico desenhado em Java
        GraficoEmpenhoView grafico = new GraficoEmpenhoView(this);

        cardEmpenho.addView(
                grafico,
                new FrameLayout.LayoutParams(
                        FrameLayout.LayoutParams.MATCH_PARENT,
                        FrameLayout.LayoutParams.MATCH_PARENT
                )
        );
    }

    // Classe responsável pelo desenho do gráfico
    public static class GraficoEmpenhoView extends View {

        private final Paint pincel = new Paint(Paint.ANTI_ALIAS_FLAG);

        public GraficoEmpenhoView(android.content.Context context) {
            super(context);
        }

        @Override
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);

            float largura = getWidth();
            float altura = getHeight();

            // Configuração das linhas do gráfico
            pincel.setColor(0xFF222222);
            pincel.setStyle(Paint.Style.STROKE);
            pincel.setStrokeWidth(1.5f);

            // Desenha a moldura
            canvas.drawRect(
                    5,
                    5,
                    largura - 5,
                    altura - 5,
                    pincel
            );

            // Pontos do gráfico
            Path caminho = new Path();

            caminho.moveTo(largura * 0.05f, altura * 0.85f);
            caminho.lineTo(largura * 0.20f, altura * 0.35f);
            caminho.lineTo(largura * 0.30f, altura * 0.65f);
            caminho.lineTo(largura * 0.40f, altura * 0.45f);
            caminho.lineTo(largura * 0.50f, altura * 0.75f);
            caminho.lineTo(largura * 0.58f, altura * 0.35f);
            caminho.lineTo(largura * 0.70f, altura * 0.48f);
            caminho.lineTo(largura * 0.83f, altura * 0.20f);
            caminho.lineTo(largura * 0.95f, altura * 0.55f);

            // Desenha a linha
            pincel.setStrokeWidth(1.5f);
            canvas.drawPath(caminho, pincel);
        }
    }
}
